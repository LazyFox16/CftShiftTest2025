package org.example.exception;

public class StatisticException extends RuntimeException {

    public StatisticException(String message) {
        super(message);
    }

    public StatisticException(Throwable cause) {
        super(cause);
    }
}
