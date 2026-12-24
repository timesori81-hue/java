package com.kh.Collections;

import com.kh.inherit.practice.Student;

public class Generics {
  public static void main(String[] args) {
    Box box = new Box();

    //box.setContent("안녕");
    box.setContent(new Student());
    //명시적 (강체 형변환) 캐스팅 오류가 발생 할 수 있다
    //java.lang.ClassCastException
    //타입의 안정성이 깨어진다
    String str = (String) box.getContent();
    System.out.println(str);




    System.out.println("=================");
    //학생을 담는 박스
    GenericBox <Student> gBox = new  GenericBox<>();
    //gBox.setContent("");//컴파일 오류
    gBox.setContent(new Student());
    //정수를 담는 박스
    GenericBox <Student> iBox = new  GenericBox<>();


  }
}
