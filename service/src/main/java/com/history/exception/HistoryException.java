package com.history.exception;

import lombok.Getter;

@Getter
public class HistoryException extends RuntimeException {

  private final String errorCode;

  public HistoryException(String message, Throwable cause, String errorCode) {
    super(message, cause);
    this.errorCode = errorCode;
  }
}
