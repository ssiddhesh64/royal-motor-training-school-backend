package com.royal.driving_shool_backend.repository;

import com.royal.driving_shool_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
