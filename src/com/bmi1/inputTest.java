package com.bmi1;

import java.util.Scanner;

public class inputTest {
  public static void main(String[] args) {
    // 입력받기
    // java표준입출력을 통해 큰솔창으로부터 사용자의 입력값을 전달 받아옴
    Scanner scan = new Scanner(System.in);

    System.out.println("이름을 입력하세요");
    //큰솔창으로부터 사용자의 입력을대기하닥 엔터를 누르면 값을 받아는 역할
    //사용자의 입력값에 공백 있는경우 공백으로 끊어서 읽어온다
    String name = scan.next();
    System.out.println(name + "님 환영합니다");
    //한줄을 몽땅 받아서 문열로 반환
    String line = scan.nextLine();
    String line1 = scan.nextLine();
    System.out.println("사용자 입력값 : "+ line);
    System.out.println("사용자 입력값 : "+ line1);
    
    
    //큰솔창으로 부터 사용자의 키와 몸무계를 입력 받아서 bmi를 출력하는 프로그램
    
  }
}
