package org.example.unit.statistic;

import org.example.exception.StatisticException;
import org.example.statistic.FloatStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FloatStatsTest {

    FloatStats floatStats;

    @BeforeEach
    void init() {
        floatStats = new FloatStats();
    }

    @Test
    void addNullValue() {
        assertThrows(StatisticException.class, () -> floatStats.add(null, false));
    }

    @Test
    void addSingleValue() {

        floatStats.add("10.5", true);

        assertEquals(1, floatStats.getNumFloats());
        assertEquals(BigDecimal.valueOf(10.5), floatStats.getMinFloat());
        assertEquals(BigDecimal.valueOf(10.5), floatStats.getMaxFloat());
        assertEquals(BigDecimal.valueOf(10.5), floatStats.getSumFloats());
    }

    @Test
    void addMultipleValues() {

        floatStats.add("10.5", true);
        floatStats.add("20.7", true);
        floatStats.add("5.2", true);

        assertEquals(3, floatStats.getNumFloats());
        assertEquals(BigDecimal.valueOf(5.2), floatStats.getMinFloat());
        assertEquals(BigDecimal.valueOf(20.7), floatStats.getMaxFloat());
        assertEquals(BigDecimal.valueOf(36.4), floatStats.getSumFloats());
    }

    @Test
    void addZeroAndNegativeValues() {

        floatStats.add("-10.5", true);
        floatStats.add("0.0", true);
        floatStats.add("5.3", true);

        assertEquals(3, floatStats.getNumFloats());
        assertEquals(BigDecimal.valueOf(-10.5), floatStats.getMinFloat());
        assertEquals(BigDecimal.valueOf(5.3), floatStats.getMaxFloat());
        assertEquals(BigDecimal.valueOf(-5.2), floatStats.getSumFloats());
    }

    @Test
    void addNonParsableValue() {
        assertThrows(StatisticException.class, () -> floatStats.add("abc", true));
    }

    @Test
    void addScientificNotationValues() {

        floatStats.add("1.23E+2", true);
        floatStats.add("5.1e-1", true);
        floatStats.add("3.45e+0", true);

        assertEquals(3, floatStats.getNumFloats());
        assertEquals(BigDecimal.valueOf(0.51), floatStats.getMinFloat());
        assertEquals(BigDecimal.valueOf(123), floatStats.getMaxFloat());
        assertEquals(BigDecimal.valueOf(126.96), floatStats.getSumFloats());
    }

    @Test
    void addBigFloat() {

        String bigFloatStr = "99999999999999.99999999999999999999999999999999999999999999999";
        floatStats.add(bigFloatStr, true);

        BigDecimal bigFloat = new BigDecimal(bigFloatStr);

        assertEquals(1, floatStats.getNumFloats());
        assertEquals(bigFloat, floatStats.getMinFloat());
        assertEquals(bigFloat, floatStats.getMaxFloat());
        assertEquals(bigFloat, floatStats.getSumFloats());
    }
}
