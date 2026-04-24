
package com.example.rel.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.rel.entity.OrderEntity;
import com.example.rel.repository.OrderRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {

 private final OrderRepository repo;

 public OrderController(OrderRepository repo){
  this.repo=repo;
 }

 @PostMapping
 public OrderEntity create(@RequestBody OrderEntity order){
  return repo.save(order);
 }

 @GetMapping
 public List<OrderEntity> getAll(){
  return repo.findAll();
 }
}
