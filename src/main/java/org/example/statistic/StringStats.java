package org.example.statistic;

import org.example.exception.StatisticException;

public class StringStats implements Stats {

    private long numStrings;
    private int maxLengthString = Integer.MIN_VALUE;
    private int minLengthString = Integer.MAX_VALUE;

    @Override
    public void add(String value, boolean isFullStats) {

        if (value == null) {
            throw new StatisticException("Value for string stats must be not null!");
        }

        numStrings++;

        if (isFullStats) {

            int length = value.length();

            if (length > maxLengthString) {
                maxLengthString = length;
            }

            if (length < minLengthString) {
                minLengthString = length;
            }
        }
    }

    @Override
    public void showFullStats() {
        if (numStrings == 0) {
            showEmptyStats();
            return;
        }

        String stats = """
                --------------------- FULL STRING STATISTIC ---------------------
                
                - Number of processed strings:    %s
                - Max string length:              %s
                - Min string length:              %s
                
                -----------------------------------------------------------------
                """.formatted(numStrings, maxLengthString, minLengthString);

        System.out.println(stats);
    }

    @Override
    public void showShortStats() {
        if (numStrings == 0) {
            showEmptyStats();
            return;
        }

        String stats = """
                --------------------- SHORT STRING STATISTIC ---------------------
                
                - Number of processed strings:    %s
                
                ------------------------------------------------------------------
                """.formatted(numStrings);

        System.out.println(stats);
    }

    private static void showEmptyStats() {
        String stats = """
                ------------------------ STRING STATISTIC -----------------------
                
                - Statistic is empty
                
                -----------------------------------------------------------------
                """;

        System.out.println(stats);
    }

    public long getNumStrings() {
        return numStrings;
    }

    public int getMaxLengthString() {
        return maxLengthString;
    }

    public int getMinLengthString() {
        return minLengthString;
    }
}
