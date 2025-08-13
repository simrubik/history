package com.history.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
@Slf4j
public class HistoryExceptionHandler {

  @ExceptionHandler(HistoryException.class)
  public ResponseEntity<HistoryErrorMessage> handleHistoryException(
      HistoryException ex, WebRequest request) {
    log.error("History exception: ", ex);
    HistoryErrorMessage errorResponse = new HistoryErrorMessage(ex.getMessage(), ex.getErrorCode());
    return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<HistoryErrorMessage> handleException(Exception ex) {
    log.error("History exception: ", ex);
    HistoryErrorMessage errorResponse = new HistoryErrorMessage(ex.getMessage(),
        HttpStatus.INTERNAL_SERVER_ERROR.name());
    return new ResponseEntity<>(errorResponse, HttpStatus.CONFLICT);
  }
}
