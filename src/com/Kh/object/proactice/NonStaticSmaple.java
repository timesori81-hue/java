package com.Kh.object.proactice;
public class NonStaticSmaple {
  // 1. 1~45 임의의 정수 출력
  public void printLottoNumber() {
    System.out.print("랜덤 값 :");
    for (int i = 0; i<6; i++){
      int num =(int) Math.floor(Math.random()*45+1);
      System.out.print(num+" ");
    }
    
    System.out.println();
  }

  // 2. 전달받은 문자를 전달받은 숫자만큼 출력
  public void outputChar(int num, char c) {
    System.out.print(c+ "문자"+ num + "개 출력 :");
    for (int i = 0; i < num; i++) {
      System.out.print(c + " ");
    }
    System.out.println();
  }

  // 3. 임의의 알파벳을 하나 리턴
  public char alphabette() {
    int num = (int) (Math.random() * 26);
    int choice = (int) (Math.random() * 2);

    if (choice == 0) {
      return (char) ('A' + num);
    } else {
      return (char) ('a' + num);
    }
  }

  // 4. 문자열과 시작인덱스, 끝인덱스를 전달받아 해당 인덱스 범위의 문자열 리턴
  public String mySubstring(String str, int index1, int index2) {
    if (str == null || str.isEmpty()) {
      return "";
    }
    return str.substring(index1, index2);
  }
}
