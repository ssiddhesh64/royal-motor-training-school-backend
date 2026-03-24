package com.royal.driving_shool_backend.controller;

import com.royal.driving_shool_backend.dto.SlotResponse;
import com.royal.driving_shool_backend.service.SlotService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/slots")
public class SlotController {

  private final SlotService slotService;

  public SlotController(SlotService slotService) {
    this.slotService = slotService;
  }

  @GetMapping
  public List<SlotResponse> getAvailableSlots() {
    return slotService.getAvailableSlots();
  }
}
