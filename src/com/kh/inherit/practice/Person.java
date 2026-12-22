package com.kh.inherit.practice;

public class Person {
 protected String name;
 private  int age;
 private  double height;
 private  double weight;

  public Person() {
  }

  public Person( int age, double height, double weight) {
    
    this.age = age;
    this.height = height;
    this.weight = weight;
  }

  public String information() {
    return ("%s\t %d\t %.1f\t%.1f".formatted(name,age, height, weight));
  }

 public String getName() {
  return name;
 }
 public void setName(String name) {
  this.name = name;
 }
 public int getAge() {
  return age;
 }
 public void setAge(int age) {
  this.age = age;
 }
 public double getHeight() {
  return height;
 }
 public void setHeight(double height) {
  this.height = height;
 }
 public double getWeight() {
  return weight;
 }
 public void setWeight(double weight) {
  this.weight = weight;
 }
 

    // println(객체) 하면 information() 내용이 출력됨
    @Override
    public String toString() {
        return information();
    }}
