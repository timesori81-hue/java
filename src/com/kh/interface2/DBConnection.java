package com.kh.interface2;

public interface DBConnection {
  //상수
  //public  static  final 생략 가능
  int DEFAULT_TIMEOUT = 30;

  //추상 메서드 
  void connect();
  void executeQuery(String sql);
  void disconnect();

}
