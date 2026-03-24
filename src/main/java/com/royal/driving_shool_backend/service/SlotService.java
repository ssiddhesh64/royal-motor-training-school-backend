package com.royal.driving_shool_backend.service;

import com.royal.driving_shool_backend.dto.SlotResponse;
import com.royal.driving_shool_backend.repository.SlotRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class SlotService {

  private final SlotRepository slotRepository;

  public SlotService(SlotRepository slotRepository) {
    this.slotRepository = slotRepository;
  }

  public List<SlotResponse> getAvailableSlots() {
    return slotRepository.findAll().stream()
        .filter(slot -> slot.getBookedCount() < slot.getCapacity())
        .map(
            slot -> {
              SlotResponse res = new SlotResponse();
              res.setId(slot.getId());
              res.setStartTime(slot.getStartTime());
              res.setEndTime(slot.getEndTime());
              res.setCapacity(slot.getCapacity());
              res.setBookedCount(slot.getBookedCount());
              return res;
            })
        .collect(Collectors.toList());
  }
}
