package org.example.exception;

import java.util.List;

public class ReaderException extends NonFatalException {

    public ReaderException(List<String> messages) {
        super(messages);
    }
}
