
package com.example.rel.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Course {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String courseName;
 private String description;

 @ManyToMany(mappedBy="courses")
 private Set<Student> students;

 public Long getId(){ return id; }
 public void setId(Long id){ this.id=id; }

 public String getCourseName(){ return courseName; }
 public void setCourseName(String courseName){ this.courseName=courseName; }

 public String getDescription(){ return description; }
 public void setDescription(String description){ this.description=description; }

 public Set<Student> getStudents(){ return students; }
 public void setStudents(Set<Student> students){ this.students=students; }
}
