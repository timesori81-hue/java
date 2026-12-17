package com.Kh.object.proactice;

public class NonStaticSmapleApp {
public static void main(String[] args) {
    NonStaticSmaple sample = new NonStaticSmaple();

    // 1. 로또 번호 출력
    sample.printLottoNumber();

    // 2. 문자 반복 출력
    sample.outputChar(5, 'a');

    // 3. 임의의 알파벳 리턴 받아서 출력
    char ch = sample.alphabette();
    System.out.println("랜덤 알파벳 : " + ch);

    // 4. 문자열 잘라서 리턴 받아서 출력
    String sub = sample.mySubstring("apple", 2, 4);
    System.out.println("잘라낸 문자열 : " + sub);
  }
}
