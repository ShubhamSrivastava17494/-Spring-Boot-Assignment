
package com.example.rel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rel.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
