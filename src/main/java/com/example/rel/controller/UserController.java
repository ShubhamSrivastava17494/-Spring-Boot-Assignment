
package com.example.rel.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.rel.entity.User;
import com.example.rel.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class UserController {

 private final UserRepository repo;

 public UserController(UserRepository repo){
  this.repo=repo;
 }

 @PostMapping
 public User create(@RequestBody User user){
  return repo.save(user);
 }

 @GetMapping
 public List<User> getAll(){
  return repo.findAll();
 }
}
