
package com.example.rel.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class OrderEntity {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private LocalDate orderDate;
 private double total;

 @ManyToOne
 @JoinColumn(name="user_id")
 private User user;

 public Long getId(){ return id; }
 public void setId(Long id){ this.id=id; }

 public LocalDate getOrderDate(){ return orderDate; }
 public void setOrderDate(LocalDate orderDate){ this.orderDate=orderDate; }

 public double getTotal(){ return total; }
 public void setTotal(double total){ this.total=total; }

 public User getUser(){ return user; }
 public void setUser(User user){ this.user=user; }
}
