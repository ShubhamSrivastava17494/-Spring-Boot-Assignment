
package com.example.rel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rel.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
