package org.altbankapi.k48.common.logging;

import java.util.regex.Pattern;

/**
 * Hides long digit runs (account, card, phone and ID numbers) and e-mail addresses.
 * It cannot recognise names or addresses: never put those in a log or an exception message.
 */
public final class DataMasker {

    private static final Pattern DIGITS = Pattern.compile("\\d{8,}");
    private static final Pattern EMAIL = Pattern.compile("[\\w.+-]{1,64}@[\\w-]{1,63}(\\.[\\w-]{1,63})+");

    private DataMasker() {
    }

    public static String mask(String text) {
        if (text == null) {
            return null;
        }
        String result = EMAIL.matcher(text).replaceAll("***@***");
        return DIGITS.matcher(result).replaceAll(m -> {
            String value = m.group();
            return "****" + value.substring(value.length() - 4);
        });
    }
}
