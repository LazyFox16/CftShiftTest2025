package org.example.util;

import org.example.model.Type;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TypeResolver {

    private static final Logger log = LoggerFactory.getLogger(TypeResolver.class);

    private TypeResolver() {
    }

    public static Type resolve(String str) {
        log.debug("Resolve type for: {}", str);

        if (str == null) {
            throw new IllegalArgumentException("String for type determination is null");
        }

        if (isInteger(str)) {
            return Type.INTEGER;
        }

        if (isFloat(str)) {
            return Type.FLOAT;
        }

        return Type.STRING;
    }

    private static boolean isInteger(String s) {

        int len = s.length();

        if (len == 0) {
            return false;
        }

        char firstChar = s.charAt(0);

        if (!isPlusMinus(firstChar) && !Character.isDigit(firstChar)) {
            return false;
        }

        for (int i = 1; i < len; i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private static boolean isFloat(String s) {

        int len = s.length();

        if (len == 0) {
            return false;
        }

        boolean hasExponent = false;
        boolean hasDot = false;
        boolean hasDigit = false;

        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {

                hasDigit = true;

            } else if (c == '.') {

                if (hasExponent || hasDot) {
                    return false;
                }

                hasDot = true;

            } else if (isPlusMinus(c)) {

                if (i != 0) {

                    char prev = s.charAt(i - 1);
                    if (!isExponent(prev)) {
                        return false;
                    }
                }

            } else if (isExponent(c)) {

                if (hasExponent || !hasDigit) {
                    return false;
                }

                hasExponent = true;

            } else {

                return false;

            }
        }

        return true;
    }

    private static boolean isExponent(char c) {
        return c == 'e' || c == 'E';
    }

    private static boolean isPlusMinus(char c) {
        return c == '-' || c == '+';
    }
}
