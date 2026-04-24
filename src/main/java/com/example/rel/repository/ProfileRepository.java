
package com.example.rel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rel.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
