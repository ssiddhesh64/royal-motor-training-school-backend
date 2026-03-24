package com.royal.driving_shool_backend.dto;

import java.time.Instant;
import lombok.Data;

@Data
public class ErrorResponse {
  private String message;
  private int status;
  private Instant timestamp;

  public ErrorResponse(String message, int status) {
    this.message = message;
    this.status = status;
    this.timestamp = Instant.now();
  }
}
