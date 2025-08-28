package org.example.unit.statistic;

import org.example.exception.StatisticException;
import org.example.statistic.IntegerStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IntegerStatsTest {

    IntegerStats integerStats;

    @BeforeEach
    void init() {
        integerStats = new IntegerStats();
    }

    @Test
    void addNullValue() {
        assertThrows(StatisticException.class, () -> integerStats.add(null, false));
    }

    @Test
    void addSingleValue() {
        integerStats.add("10", true);

        assertEquals(1, integerStats.getNumIntegers());
        assertEquals(BigInteger.valueOf(10), integerStats.getMinInteger());
        assertEquals(BigInteger.valueOf(10), integerStats.getMaxInteger());
        assertEquals(BigInteger.valueOf(10), integerStats.getSumIntegers());
    }

    @Test
    void addMultipleValues() {
        integerStats.add("10", true);
        integerStats.add("20", true);
        integerStats.add("5", true);

        assertEquals(3, integerStats.getNumIntegers());
        assertEquals(BigInteger.valueOf(5), integerStats.getMinInteger());
        assertEquals(BigInteger.valueOf(20), integerStats.getMaxInteger());
        assertEquals(BigInteger.valueOf(35), integerStats.getSumIntegers());
    }

    @Test
    void addZeroAndNegativeValues() {
        integerStats.add("-10", true);
        integerStats.add("0", true);
        integerStats.add("5", true);

        assertEquals(3, integerStats.getNumIntegers());
        assertEquals(BigInteger.valueOf(-10), integerStats.getMinInteger());
        assertEquals(BigInteger.valueOf(5), integerStats.getMaxInteger());
        assertEquals(BigInteger.valueOf(-5), integerStats.getSumIntegers());
    }

    @Test
    void addNonParsableValue() {
        assertThrows(StatisticException.class, () -> integerStats.add("abc", true));
    }

    @Test
    void addBigInt() {

        String bigIntStr = "9999999999999999999999999999999999999999999999999999999999999";
        integerStats.add(bigIntStr, true);

        BigInteger bigInt = new BigInteger(bigIntStr);

        assertEquals(1, integerStats.getNumIntegers());
        assertEquals(bigInt, integerStats.getMinInteger());
        assertEquals(bigInt, integerStats.getMaxInteger());
        assertEquals(bigInt, integerStats.getSumIntegers());
    }
}
