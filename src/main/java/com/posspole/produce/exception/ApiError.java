package com.posspole.produce.exception;

import java.time.OffsetDateTime;

public class ApiError {
  private String message;
  private String path;
  private OffsetDateTime timestamp = OffsetDateTime.now();

  public ApiError() {}
  public ApiError(String message, String path) { this.message = message; this.path = path; }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }
  public String getPath() { return path; }
  public void setPath(String path) { this.path = path; }
  public OffsetDateTime getTimestamp() { return timestamp; }
  public void setTimestamp(OffsetDateTime timestamp) { this.timestamp = timestamp; }
}
