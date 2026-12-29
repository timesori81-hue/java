package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectionUtil {
  //생성자의 접근제한자를  막아서 생성을 못하도록 
 private connectionUtil(){}

  
  //정적메서드- 클래스명.메서드명
  //데이터베이스의 접속 정보
 public static Connection getConnection(){
 try {
  return DriverManager.getConnection(DBUtil.URL,DBUtil.USER,DBUtil.PASSWORD);
 } catch (SQLException e) {
   e.printStackTrace();
   System.out.println("커넥션 생성 실패");
   return null;
  }
 }
}
