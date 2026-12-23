package org.altbankapi.k48.security.config;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import lombok.extern.slf4j.Slf4j;
import org.altbankapi.k48.security.session.SessionStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.security.converter.RsaKeyConverters;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Clock;
import java.util.UUID;

/** RS256 signing keys, and the checks every incoming access token must pass. */
@Slf4j
@Configuration(proxyBeanMethods = false)
public class JwtConfig {

    @Bean
    Clock securityClock() {
        return Clock.systemUTC();
    }

    @Bean
    RSAKey jwtKey(SecurityProperties properties) {
        SecurityProperties.Jwt jwt = properties.jwt();
        if (jwt.privateKey() != null && jwt.publicKey() != null) {
            RSAPublicKey publicKey = publicKey(jwt.publicKey());
            if (publicKey.getModulus().bitLength() < 2048) {
                throw new IllegalStateException("The JWT key must be at least 2048 bits");
            }
            return new RSAKey.Builder(publicKey).privateKey(privateKey(jwt.privateKey()))
                    .keyID("altbank-1").build();
        }
        if (!jwt.allowEphemeralKey()) {
            throw new IllegalStateException("Set altbank.security.jwt.private-key and public-key");
        }
        log.warn("Using a temporary JWT key: every token becomes invalid at restart. Development only.");
        try {
            KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
            generator.initialize(2048);
            KeyPair pair = generator.generateKeyPair();
            return new RSAKey.Builder((RSAPublicKey) pair.getPublic())
                    .privateKey((RSAPrivateKey) pair.getPrivate())
                    .keyID(UUID.randomUUID().toString()).build();
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException(ex);
        }
    }

    @Bean
    JwtEncoder jwtEncoder(RSAKey jwtKey) {
        return new NimbusJwtEncoder(new ImmutableJWKSet<>(new JWKSet(jwtKey)));
    }

    /** Signature, expiry and issuer, plus audience and a live server-side session (so logout is immediate). */
    @Bean
    JwtDecoder jwtDecoder(RSAKey jwtKey, SecurityProperties properties, SessionStore sessions, Clock securityClock) {
        NimbusJwtDecoder decoder;
        try {
            decoder = NimbusJwtDecoder.withPublicKey(jwtKey.toRSAPublicKey()).build();
        } catch (com.nimbusds.jose.JOSEException ex) {
            throw new IllegalStateException(ex);
        }
        OAuth2TokenValidator<Jwt> audience = token -> token.getAudience() != null
                && token.getAudience().contains(properties.jwt().audience())
                ? OAuth2TokenValidatorResult.success() : invalid("Wrong audience");
        OAuth2TokenValidator<Jwt> session = token -> {
            String sid = token.getClaimAsString("sid");
            return sid != null && sessions.isActive(sid, securityClock.instant())
                    ? OAuth2TokenValidatorResult.success() : invalid("Session ended");
        };
        decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(
                JwtValidators.createDefaultWithIssuer(properties.jwt().issuer()), audience, session));
        return decoder;
    }

    private static OAuth2TokenValidatorResult invalid(String reason) {
        return OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token", reason, null));
    }

    private static RSAPublicKey publicKey(Resource resource) {
        try (InputStream in = resource.getInputStream()) {
            return RsaKeyConverters.x509().convert(in);
        } catch (IOException ex) {
            throw new UncheckedIOException("Cannot read the JWT public key", ex);
        }
    }

    private static RSAPrivateKey privateKey(Resource resource) {
        try (InputStream in = resource.getInputStream()) {
            return RsaKeyConverters.pkcs8().convert(in);
        } catch (IOException ex) {
            throw new UncheckedIOException("Cannot read the JWT private key", ex);
        }
    }
}
