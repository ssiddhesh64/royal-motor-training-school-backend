package com.royal.driving_shool_backend.service;

import com.royal.driving_shool_backend.dto.BookingResponse;
import com.royal.driving_shool_backend.dto.CreateBookingRequest;
import com.royal.driving_shool_backend.exception.ResourceNotFoundException;
import com.royal.driving_shool_backend.exception.SlotFullException;
import com.royal.driving_shool_backend.model.Booking;
import com.royal.driving_shool_backend.model.Slot;
import com.royal.driving_shool_backend.model.User;
import com.royal.driving_shool_backend.repository.BookingRepository;
import com.royal.driving_shool_backend.repository.SlotRepository;
import com.royal.driving_shool_backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

  private final SlotRepository slotRepository;
  private final BookingRepository bookingRepository;
  private final UserRepository userRepository;

  public BookingService(
      SlotRepository slotRepository,
      BookingRepository bookingRepository,
      UserRepository userRepository) {
    this.slotRepository = slotRepository;
    this.bookingRepository = bookingRepository;
    this.userRepository = userRepository;
  }

  @Transactional
  public BookingResponse bookSlot(CreateBookingRequest request) {

    Slot slot = slotRepository.findByIdForUpdate(request.getSlotId());

    if (slot.getBookedCount() >= slot.getCapacity()) {
      throw new SlotFullException("Slot is already full");
    }

    User user =
        userRepository
            .findById(request.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    Booking booking = new Booking();
    booking.setUser(user);
    booking.setSlot(slot);

    bookingRepository.save(booking);

    slot.setBookedCount(slot.getBookedCount() + 1);

    BookingResponse response = new BookingResponse();
    response.setBookingId(booking.getId());
    response.setUserId(user.getId());
    response.setSlotId(slot.getId());
    response.setStatus(booking.getStatus().name());
    response.setCreatedAt(booking.getCreated_at());

    return response;
  }
}
