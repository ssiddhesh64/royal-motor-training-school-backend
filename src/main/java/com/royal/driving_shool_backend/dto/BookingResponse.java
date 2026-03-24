package com.royal.driving_shool_backend.dto;

import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingResponse {
  private Long bookingId;
  private Long userId;
  private Long slotId;
  private String status;
  private Instant createdAt;
}
