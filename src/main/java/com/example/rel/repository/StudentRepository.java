
package com.example.rel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rel.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
