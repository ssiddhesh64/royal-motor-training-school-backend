// File: src/main/java/com/royal/driving_shool_backend/model/Instructor.java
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
@Table(name = "instructors")
public class Instructor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(name = "vehicle_type")
  private String vehicleType;

  @Column(name = "created_at")
  private Instant created_at = Instant.now();
}
