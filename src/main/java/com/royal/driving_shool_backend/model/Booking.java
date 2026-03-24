// File: src/main/java/com/royal/driving_shool_backend/model/Booking.java
package com.royal.driving_shool_backend.model;

import com.royal.driving_shool_backend.enums.BookingStatus;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(
    name = "bookings",
    uniqueConstraints = {
      @UniqueConstraint(
          name = "uk_user_slot",
          columnNames = {"user_id", "slot_id"})
    })
public class Booking {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(optional = false)
  @JoinColumn(name = "slot_id", nullable = false)
  private Slot slot;

  @Column(nullable = false)
  private BookingStatus status;

  @Column(name = "created_at")
  private Instant created_at = Instant.now();
}
