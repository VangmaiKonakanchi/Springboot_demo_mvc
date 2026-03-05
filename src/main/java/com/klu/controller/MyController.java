package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.Vehicle;

@RestController
@RequestMapping("/di")
public class MyController 
{
 @Autowired
 @Qualifier("bike")
 Vehicle v1;
 @Autowired
 @Qualifier("car")
 Vehicle c1;
 @GetMapping("/bike")
 public String bike()
 {
  return v1.start();
 }
 @GetMapping("/car")
 public String Car() 
 {
	 return c1.start();
 }

}