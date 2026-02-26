package com.example.jsonapi.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class JsonService {

 public Object getKey(Map<String,Object> json,String key){
  return json.get(key);
 }

 public Map<String,Object> replace(Map<String,Object> json,String key,Object value){
  json.put(key,value);
  return json;
 }

 public Map<String,Object> add(Map<String,Object> json,String key,Object value){
  json.put(key,value);
  return json;
 }

 public Map<String,Object> delete(Map<String,Object> json,String key){
  json.remove(key);
  return json;
 }

 public Map<String,Object> merge(Map<String,Object> json1,Map<String,Object> json2){
  json1.putAll(json2);
  return json1;
 }

}