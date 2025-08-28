package org.example.exception;

public class FatalException extends RuntimeException {

    public FatalException(String message, Throwable cause) {
        super(message, cause);
    }
}
