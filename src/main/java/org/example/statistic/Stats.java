package org.example.statistic;

public interface Stats {

    void add(String value, boolean isFullStats);
    void showFullStats();
    void showShortStats();
}
