package com.bmi.object.object;

import com.bmi.util.ScannerUtil;

public class Bmi {
  public  void  printHello(){
    System.out.println("""
      BMI계산기
      환영합니다
      키와 몸무게를 입력하시면 BMI를 구해드려요
      """);
  }

  public  void  printBmi(){
    //1. 사용자의 키를 입력 받기
    double h =  ScannerUtil.getDouble("키를 입력해주세요");
    //2. 사용자의 몸무계를 입력 받기
    double w = ScannerUtil.getDouble("몸무계");
    //3.bmi를 구하기
    double bmi = w / (h * h);
    //4.bmi를 출력하기
    System.out.println("BMI: %.2f".formatted(bmi));
    System.out.println();
  }



}
