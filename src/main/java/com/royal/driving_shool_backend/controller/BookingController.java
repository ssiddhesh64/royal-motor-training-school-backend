package com.royal.driving_shool_backend.controller;

import com.royal.driving_shool_backend.dto.BookingResponse;
import com.royal.driving_shool_backend.dto.CreateBookingRequest;
import com.royal.driving_shool_backend.service.BookingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

  private final BookingService bookingService;

  public BookingController(BookingService bookingService) {
    this.bookingService = bookingService;
  }

  @PostMapping
  public BookingResponse createBooking(@RequestBody CreateBookingRequest request) {
    return bookingService.bookSlot(request);
  }
}
