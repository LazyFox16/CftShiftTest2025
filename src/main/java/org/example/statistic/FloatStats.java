package org.example.statistic;

import org.example.exception.StatisticException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FloatStats implements Stats {

    private static final int SCALE = 1;

    private long numFloats;
    private BigDecimal minFloat;
    private BigDecimal maxFloat;
    private BigDecimal sumFloats = BigDecimal.ZERO;

    @Override
    public void add(String value, boolean isFullStats) {

        if (value == null) {
            throw new StatisticException("Value for float stats must be not null!");
        }

        numFloats++;

        if (isFullStats) {

            BigDecimal floatValue = parseFloat(value);

            if (minFloat == null || maxFloat == null) {

                minFloat = maxFloat = floatValue;

            } else {

                if (floatValue.compareTo(maxFloat) > 0) {
                    maxFloat = floatValue;
                }

                if (floatValue.compareTo(minFloat) < 0) {
                    minFloat = floatValue;
                }
            }

            sumFloats = sumFloats.add(floatValue);
        }
    }

    private static BigDecimal parseFloat(String value) {
        try {
           return new BigDecimal(value);
        } catch (NumberFormatException e) {
            throw new StatisticException(e);
        }
    }

    public void showFullStats() {
        if (numFloats == 0) {
            showEmptyStats();
            return;
        }

        BigDecimal avgFloat = sumFloats.divide(BigDecimal.valueOf(numFloats), SCALE, RoundingMode.HALF_UP);

        String stats = """
                --------------------- FULL FLOAT STATISTIC ---------------------
                
                - Number of processed floats:    %s
                - Max float value:               %s
                - Min float value:               %s
                - Sum of all floats:             %s
                - Avg of all floats:             %s
                
                -----------------------------------------------------------------
                """.formatted(numFloats, maxFloat, minFloat, sumFloats, avgFloat);

        System.out.println(stats);
    }

    public void showShortStats() {
        if (numFloats == 0) {
            showEmptyStats();
            return;
        }

        String stats = """
                --------------------- SHORT FLOAT STATISTIC ---------------------
                
                - Number of processed floats:    %s
                
                -----------------------------------------------------------------
                """.formatted(numFloats);

        System.out.println(stats);
    }

    private static void showEmptyStats() {
        String stats = """
                ------------------------- FLOAT STATISTIC -----------------------
                
                - Statistic is empty
                
                -----------------------------------------------------------------
                """;

        System.out.println(stats);
    }

    public long getNumFloats() {
        return numFloats;
    }

    public BigDecimal getMinFloat() {
        return minFloat;
    }

    public BigDecimal getMaxFloat() {
        return maxFloat;
    }

    public BigDecimal getSumFloats() {
        return sumFloats;
    }
}

