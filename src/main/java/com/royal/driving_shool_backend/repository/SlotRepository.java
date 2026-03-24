package com.royal.driving_shool_backend.repository;

import com.royal.driving_shool_backend.model.Slot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SlotRepository extends JpaRepository<Slot, Long> {

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("SELECT s FROM Slot s WHERE s.id = :id")
  Slot findByIdForUpdate(@Param("id") Long id);
}
