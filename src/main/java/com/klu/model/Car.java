package com.klu.model;

import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle 
{
  
  public String start() {
    return move();
  }
  
  public String move() {
    return "i am happy to drive";
  }
  
}