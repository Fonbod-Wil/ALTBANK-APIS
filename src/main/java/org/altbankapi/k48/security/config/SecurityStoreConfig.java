package org.altbankapi.k48.security.config;

import org.altbankapi.k48.security.credential.CredentialStore;
import org.altbankapi.k48.security.credential.InMemoryCredentialStore;
import org.altbankapi.k48.security.credential.JdbcCredentialStore;
import org.altbankapi.k48.security.session.InMemorySessionStore;
import org.altbankapi.k48.security.session.JdbcSessionStore;
import org.altbankapi.k48.security.session.SessionStore;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.simple.JdbcClient;

import java.util.Locale;

/**
 * {@code altbank.security.store}: "memory" (development, lost at restart, one instance only) or
 * "jdbc" (tables in db/security-schema-oracle.sql). There is no default on purpose.
 */
@Configuration(proxyBeanMethods = false)
public class SecurityStoreConfig {

    @Bean
    @ConditionalOnProperty(name = "altbank.security.store", havingValue = "memory")
    CredentialStore inMemoryCredentialStore() {
        return new InMemoryCredentialStore();
    }

    @Bean
    @ConditionalOnProperty(name = "altbank.security.store", havingValue = "memory")
    SessionStore inMemorySessionStore() {
        return new InMemorySessionStore();
    }

    @Bean
    @ConditionalOnProperty(name = "altbank.security.store", havingValue = "jdbc")
    CredentialStore jdbcCredentialStore(JdbcClient jdbc) {
        return new JdbcCredentialStore(jdbc);
    }

    @Bean
    @ConditionalOnProperty(name = "altbank.security.store", havingValue = "jdbc")
    SessionStore jdbcSessionStore(JdbcClient jdbc) {
        return new JdbcSessionStore(jdbc);
    }

    @Bean
    ApplicationRunner bootstrapCredentials(CredentialStore credentials, SecurityProperties properties) {
        return args -> properties.bootstrap().stream()
                .filter(b -> b.passwordHash() != null && !b.passwordHash().isBlank())
                .forEach(b -> credentials.insertIfAbsent(
                        b.userCode().trim().toUpperCase(Locale.ROOT), b.passwordHash().trim()));
    }
}
