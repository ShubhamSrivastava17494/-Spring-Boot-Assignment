
package com.example.rel.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.rel.entity.Course;
import com.example.rel.repository.CourseRepository;

@RestController
@RequestMapping("/courses")
public class CourseController {

 private final CourseRepository repo;

 public CourseController(CourseRepository repo){
  this.repo=repo;
 }

 @PostMapping
 public Course create(@RequestBody Course c){
  return repo.save(c);
 }

 @GetMapping
 public List<Course> getAll(){
  return repo.findAll();
 }
}
