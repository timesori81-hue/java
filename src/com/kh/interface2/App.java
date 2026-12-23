package com.kh.interface2;

public class App {
 public static void main(String[] args) {
 DBConnection dbc1 = new Oracle();
 DBConnection dbc2 = new MySQL();
 DBConnection dbc3 = new MariaDB();
  //인터페이스 구현체는  모두 동일한 메서드르 가지고 있다
  //-> 사용 방법이 똑같다 -> 인터페이스의 설계와 약속
 dbc1.connect();
 dbc2.connect();
 dbc3.connect();
 }
}
