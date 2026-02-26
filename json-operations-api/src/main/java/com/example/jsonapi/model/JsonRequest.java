package com.example.jsonapi.model;

import java.util.Map;

public class JsonRequest {

 private Map<String,Object> json;
 private String key;
 private Object value;

 public Map<String, Object> getJson() {
  return json;
 }

 public void setJson(Map<String, Object> json) {
  this.json = json;
 }

 public String getKey() {
  return key;
 }

 public void setKey(String key) {
  this.key = key;
 }

 public Object getValue() {
  return value;
 }

 public void setValue(Object value) {
  this.value = value;
 }
}