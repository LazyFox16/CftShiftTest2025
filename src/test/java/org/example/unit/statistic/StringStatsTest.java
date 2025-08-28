package org.example.unit.statistic;

import org.example.exception.StatisticException;
import org.example.statistic.StringStats;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StringStatsTest {

    StringStats stringStats;

    @BeforeEach
    void init() {
        stringStats = new StringStats();
    }

    @Test
    void addNullValue() {
        assertThrows(StatisticException.class, () -> stringStats.add(null, false));
    }

    @Test
    void addSingleValue() {

        stringStats.add("hello", true);

        assertEquals(1, stringStats.getNumStrings());
        assertEquals(5, stringStats.getMinLengthString());
        assertEquals(5, stringStats.getMaxLengthString());
    }

    @Test
    void addMultipleValues() {

        stringStats.add("kitty", true);
        stringStats.add("pussycat", true);
        stringStats.add("cat", true);

        assertEquals(3, stringStats.getNumStrings());
        assertEquals(3, stringStats.getMinLengthString());
        assertEquals(8, stringStats.getMaxLengthString());
    }

    @Test
    void addMultipleWithEmptyString() {

        stringStats.add("kitty", true);
        stringStats.add("", true);
        stringStats.add("cat", true);

        assertEquals(3, stringStats.getNumStrings());
        assertEquals(0, stringStats.getMinLengthString());
        assertEquals(5, stringStats.getMaxLengthString());
    }
}
