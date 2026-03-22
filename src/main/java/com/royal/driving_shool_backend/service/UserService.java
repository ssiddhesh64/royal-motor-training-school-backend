package com.royal.driving_shool_backend.service;

import com.royal.driving_shool_backend.model.User;
import com.royal.driving_shool_backend.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  private final UserRepository repo;

  public UserService(UserRepository repo) {
    this.repo = repo;
  }

  public User createUser(User user) {
    return repo.save(user);
  }

  public List<User> getUsers() {
    return repo.findAll();
  }
}
