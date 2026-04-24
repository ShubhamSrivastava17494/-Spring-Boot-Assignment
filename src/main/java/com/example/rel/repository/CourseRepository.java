
package com.example.rel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rel.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
