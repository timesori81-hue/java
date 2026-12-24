package com.kh.Collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kh.inherit.practice.Employee;
import com.kh.inherit.practice.Student;

public class MapEx02 {
  public static void main(String[] args) {
    //map에 리스트를 담아 보자
    List<Student> stuList = new ArrayList<>();
    List<Employee> empList = new ArrayList<>();

    stuList.add(new Student());
    //화면에 전달 데이터를 만들때<String,Object> 타입을 먾이 사용한다
    //map -> json형태의 문자열로 변환후 화면에 전달
    Map<String,Object> map = new HashMap<>();
    map.put("Students", stuList);
    map.put("emps", empList);

    System.out.println(map);

  }
}
