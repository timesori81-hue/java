package com.kh.Collections;

import java.util.ArrayList;
import java.util.List;

import com.kh.inherit.practice.Student;



public class Ex01 {
  public static void main(String[] args) {
    //5명 학생을 리슽에 추가하고 리스트의 사이즈를 출력한다
    //<T> : 제네릭문법
    List<Student> list = new ArrayList<>();
    list.add(new Student("학생1", 0, 0, 0, 0, ""));
    list.add(new Student("학생2", 0, 0, 0, 0, ""));
    list.add(new Student("학생3", 0, 0, 0, 0, ""));
    list.add(new Student("학생4", 0, 0, 0, 0, ""));
    list.add(new Student("학생5", 0, 0, 0, 0, ""));

    System.out.println(list);
    for(Student s : list){
      System.out.println(s);
    }
    System.out.println("전체 학생수 : " + list.size());
    list.remove(3);
    System.out.println("전체 학생수 : " + list.size());
    

  }
}
