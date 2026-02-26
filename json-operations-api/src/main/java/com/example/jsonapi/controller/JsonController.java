package com.example.jsonapi.controller;

import com.example.jsonapi.model.JsonRequest;
import com.example.jsonapi.model.MergeRequest;
import com.example.jsonapi.service.JsonService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/json")
public class JsonController {

 private final JsonService service;

 public JsonController(JsonService service){
  this.service = service;
 }

 @PostMapping("/key")
 public Object getKey(@RequestBody JsonRequest req){
  return service.getKey(req.getJson(),req.getKey());
 }

 @PostMapping("/replace")
 public Map<String,Object> replace(@RequestBody JsonRequest req){
  return service.replace(req.getJson(),req.getKey(),req.getValue());
 }

 @PostMapping("/add")
 public Map<String,Object> add(@RequestBody JsonRequest req){
  return service.add(req.getJson(),req.getKey(),req.getValue());
 }

 @DeleteMapping("/delete")
 public Map<String,Object> delete(@RequestBody JsonRequest req){
  return service.delete(req.getJson(),req.getKey());
 }

 @PostMapping("/merge")
 public Map<String,Object> merge(@RequestBody MergeRequest req){
  return service.merge(req.getJson1(),req.getJson2());
 }

}