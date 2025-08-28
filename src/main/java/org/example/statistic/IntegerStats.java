package org.example.statistic;

import org.example.exception.StatisticException;

import java.math.BigInteger;

public class IntegerStats implements Stats {

    private long numIntegers;
    private BigInteger minInteger;
    private BigInteger maxInteger;
    private BigInteger sumIntegers = BigInteger.ZERO;

    @Override
    public void add(String value, boolean isFullStats) {

        if (value == null) {
            throw new StatisticException("Value for integer stats must be not null!");
        }

        numIntegers++;

        if (isFullStats) {

            BigInteger intValue = parseInt(value);

            if (minInteger == null || maxInteger == null) {

                minInteger = maxInteger = intValue;

            } else {

                if (intValue.compareTo(maxInteger) > 0) {
                    maxInteger = intValue;
                }

                if (intValue.compareTo(minInteger) < 0) {
                    minInteger = intValue;
                }
            }

            sumIntegers = sumIntegers.add(intValue);
        }
    }

    private static BigInteger parseInt(String value) {
        try {
            return new BigInteger(value);
        } catch (NumberFormatException e) {
            throw new StatisticException(e);
        }
    }

    @Override
    public void showFullStats() {
        if (numIntegers == 0) {
            showEmptyStats();
            return;
        }

        BigInteger avgInteger = sumIntegers.divide(BigInteger.valueOf(numIntegers));

        String stats = """
                -------------------- FULL INTEGER STATISTIC --------------------
                
                - Number of processed integers:    %s
                - Max integer value:               %s
                - Min integer value:               %s
                - Sum of all integers:             %s
                - Avg of all integers:             %s
                
                -----------------------------------------------------------------
                """.formatted(numIntegers, maxInteger, minInteger, sumIntegers, avgInteger);

        System.out.println(stats);
    }

    @Override
    public void showShortStats() {
        if (numIntegers == 0) {
            showEmptyStats();
            return;
        }

        String stats = """
                ------------------- SHORT INTEGER STATISTIC ---------------------
                
                - Number of processed integers:    %s
                
                -----------------------------------------------------------------
                """.formatted(numIntegers);

        System.out.println(stats);
    }

    private static void showEmptyStats() {
        String stats = """
                ------------------------ INTEGER STATISTIC ----------------------
                
                - Statistic is empty
                
                -----------------------------------------------------------------
                """;

        System.out.println(stats);
    }

    public BigInteger getSumIntegers() {
        return sumIntegers;
    }

    public BigInteger getMaxInteger() {
        return maxInteger;
    }

    public BigInteger getMinInteger() {
        return minInteger;
    }

    public long getNumIntegers() {
        return numIntegers;
    }
}
