package com.kh.inherit.practice;

import com.kh.interface1.Printable;
import com.kh.interface1.Saveable;

public class Person implements Printable, Saveable {
    protected String name;
    private int age;
    private double height;
    private double weight;

    public Person() {
    }

    public Person(int age, double height, double weight) {
        this.age = age;
        this.height = height;
        this.weight = weight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String information() {
        return "%s\t%d\t%.2f\t%.2f".formatted(name, age, height, weight);
    }

    @Override
    public void printInfo() {
        System.out.println(information());
    }

    @Override
    public void  save() {
      System.out.println(getName() + "님의 정보를 저장 하였습니다");
    }
}