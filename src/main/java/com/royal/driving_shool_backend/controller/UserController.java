package com.royal.driving_shool_backend.controller;

import com.royal.driving_shool_backend.model.User;
import com.royal.driving_shool_backend.service.UserService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

  private final UserService service;

  public UserController(UserService service) {
    this.service = service;
  }

  @PostMapping
  public User createUser(@RequestBody User user) {
    return service.createUser(user);
  }

  @GetMapping
  public List<User> getUsers() {
    return service.getUsers();
  }
}
