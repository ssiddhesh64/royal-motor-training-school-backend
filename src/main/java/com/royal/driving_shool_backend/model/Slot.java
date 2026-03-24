// File: src/main/java/com/royal/driving_shool_backend/model/Slot.java
package com.royal.driving_shool_backend.model;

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
    name = "slots",
    indexes = {
      @Index(name = "idx_start_time", columnList = "start_time"),
    })
public class Slot {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "instructor_id", nullable = false)
  private Instructor instructor;

  @Column(name = "start_time", nullable = false)
  private Instant startTime;

  @Column(name = "end_time", nullable = false)
  private Instant endTime;

  private int capacity = 1;

  @Column(name = "booked_count", nullable = false)
  private int bookedCount = 0;

  @Column(name = "created_at")
  private Instant created_at = Instant.now();
}
