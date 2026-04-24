
package com.example.rel.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class User {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String name;
 private String email;

 @OneToOne(mappedBy="user", cascade=CascadeType.ALL)
 private Profile profile;

 @OneToMany(mappedBy="user", cascade=CascadeType.ALL)
 private List<OrderEntity> orders;

 public Long getId(){ return id; }
 public void setId(Long id){ this.id=id; }

 public String getName(){ return name; }
 public void setName(String name){ this.name=name; }

 public String getEmail(){ return email; }
 public void setEmail(String email){ this.email=email; }

 public Profile getProfile(){ return profile; }
 public void setProfile(Profile profile){
  this.profile=profile;
  if(profile!=null){ profile.setUser(this); }
 }

 public List<OrderEntity> getOrders(){ return orders; }
 public void setOrders(List<OrderEntity> orders){
  this.orders=orders;
  if(orders!=null){
   for(OrderEntity o:orders){ o.setUser(this); }
  }
 }
}
