package org.example.exception;

import java.util.List;

public class NonFatalException extends RuntimeException {

  private final List<String> messages;

  public NonFatalException(List<String> messages) {
    super();
    this.messages = messages;
  }

  public List<String> getMessages() {
    return messages;
  }
}
