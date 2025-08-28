package org.example.exception;

public class WritingException extends FatalException {

    public WritingException(String message, Throwable cause) {
        super(message, cause);
    }
}
