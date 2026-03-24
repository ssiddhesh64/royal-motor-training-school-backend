package com.royal.driving_shool_backend.dto;

import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SlotResponse {
  private Long id;
  private Instant startTime;
  private Instant endTime;
  private int capacity;
  private int bookedCount;
}
