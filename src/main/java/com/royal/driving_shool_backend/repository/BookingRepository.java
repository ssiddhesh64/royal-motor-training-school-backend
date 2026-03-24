package com.royal.driving_shool_backend.repository;

import com.royal.driving_shool_backend.model.Booking;
import com.royal.driving_shool_backend.model.Slot;
import com.royal.driving_shool_backend.model.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
  Optional<Booking> findByUserAndSlot(User user, Slot slot);
}
