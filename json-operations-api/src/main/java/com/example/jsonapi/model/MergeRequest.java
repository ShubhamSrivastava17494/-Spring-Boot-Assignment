package com.example.jsonapi.model;

import java.util.Map;

public class MergeRequest {

 private Map<String,Object> json1;
 private Map<String,Object> json2;

 public Map<String, Object> getJson1() {
  return json1;
 }

 public void setJson1(Map<String, Object> json1) {
  this.json1 = json1;
 }

 public Map<String, Object> getJson2() {
  return json2;
 }

 public void setJson2(Map<String, Object> json2) {
  this.json2 = json2;
 }

}