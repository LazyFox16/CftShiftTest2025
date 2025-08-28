package org.example.unit.util;

import org.example.model.Type;
import org.example.util.TypeResolver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TypeResolverTest {

    @Test
    void resolvePositiveInteger() {
        assertEquals(Type.INTEGER, TypeResolver.resolve("123"));
    }

    @Test
    void resolveNegativeInteger() {
        assertEquals(Type.INTEGER, TypeResolver.resolve("-123"));
    }

    @Test
    void resolveFloat() {
        assertEquals(Type.FLOAT, TypeResolver.resolve("123.45"));
    }

    @Test
    void resolveNegativeFloat() {
        assertEquals(Type.FLOAT, TypeResolver.resolve("-123.01"));
    }

    @Test
    void resolveString() {
        assertEquals(Type.STRING, TypeResolver.resolve("hello"));
    }

    @Test
    void resolveStringWithNumbers() {
        assertEquals(Type.STRING, TypeResolver.resolve("123a"));
    }

    @Test
    void resolveEmptyString() {
        assertEquals(Type.STRING, TypeResolver.resolve(""));
    }

    @Test
    void resolveNull() {
        assertThrows(IllegalArgumentException.class, () -> TypeResolver.resolve(null));
    }

    @Test
    void resolveSpaceString() {
        assertEquals(Type.STRING, TypeResolver.resolve(" "));
    }

    @Test
    void resolveFloatWithoutRightNumbers() {
        assertEquals(Type.FLOAT, TypeResolver.resolve("0."));
    }

    @Test
    void resolveScientificNotation() {
        assertEquals(Type.FLOAT, TypeResolver.resolve("1.23E4"));
    }

    @Test
    void resolveNegativeScientificNotation() {
        assertEquals(Type.FLOAT, TypeResolver.resolve("-1.23E-4"));
    }

    @Test
    void resolveStringNan() {
        assertEquals(Type.STRING, TypeResolver.resolve("NaN"));
    }

    @Test
    void resolveStringInfinity() {
        assertEquals(Type.STRING, TypeResolver.resolve("Infinity"));
    }

    @Test
    void resolveStringPositiveInfinity() {
        assertEquals(Type.STRING, TypeResolver.resolve("+Infinity"));
    }

    @Test
    void resolveStringNegativeInfinity() {
        assertEquals(Type.STRING, TypeResolver.resolve("-Infinity"));
    }

    @Test
    void resolveStringLoverCaseSuffix() {
        assertEquals(Type.STRING, TypeResolver.resolve("0.123f"));
    }

    @Test
    void resolveStringUpperCaseSuffix() {
        assertEquals(Type.STRING, TypeResolver.resolve("0.123F"));
    }

    @Test
    void resolveFloatWithoutLeftPart() {
        assertEquals(Type.FLOAT, TypeResolver.resolve(".123"));
    }

    @Test
    void resolveStringByFloatSuffix() {
        assertEquals(Type.STRING, TypeResolver.resolve("f"));
    }

    @Test
    void resolveStringByDoubleSuffix() {
        assertEquals(Type.STRING, TypeResolver.resolve("d"));
    }

    @Test
    void resolveStringLoverCaseDoubleSuffix() {
        assertEquals(Type.STRING, TypeResolver.resolve("0.123d"));
    }

    @Test
    void resolveStringUpperCaseDoubleSuffix() {
        assertEquals(Type.STRING, TypeResolver.resolve("0.123D"));
    }
}



