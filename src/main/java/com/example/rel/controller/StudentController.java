
package com.example.rel.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.rel.entity.Student;
import com.example.rel.repository.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {

 private final StudentRepository repo;

 public StudentController(StudentRepository repo){
  this.repo=repo;
 }

 @PostMapping
 public Student create(@RequestBody Student s){
  return repo.save(s);
 }

 @GetMapping
 public List<Student> getAll(){
  return repo.findAll();
 }
}
