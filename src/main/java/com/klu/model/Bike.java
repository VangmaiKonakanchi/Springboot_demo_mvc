package com.klu.model;

import org.springframework.stereotype.Component;

@Component("bike")
public class Bike implements Vehicle{

  @Override
  public String start() {
    
    return move();
  }

  @Override
  public String move() {
    return "bike moved happyyyy!!";
  }

}