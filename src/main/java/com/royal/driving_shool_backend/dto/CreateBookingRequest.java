package com.royal.driving_shool_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateBookingRequest {
  private Long userId;
  private Long slotId;
}
