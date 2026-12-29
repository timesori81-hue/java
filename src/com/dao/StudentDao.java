package com.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.dto.StudentDto;
import com.util.DBUtil;

/*
 * DAO (Data Access Object)
 * 데이터베이스에 접근해서 데이터의 입력, 수정, 삭제, 조회를 처리
 * - 입력, 수정, 삭제의 경우 반환값은 몇건이 처리 되었는지 int 타입으로 반환됨
 * - 조회의 경우 조회된 데이터가 결과집합 ResultSet 으로 반환됨
 */
public class StudentDao {

  /**
   * 학생 테이블에서 학생의 목록을 조회 하여 반환
   * @return List<StudentDto> 학생목록
   */
  public List<StudentDto> getList() {

    //학생목록을 만들고 학생을 추가 
    List<StudentDto> list = new ArrayList<>();
    // 데이터 베이스에 연결 하기위해 connection을 얻어온다!
    try {
      Connection con = DBUtil.getConnection();
      //Statement : 쿼리의 결과를 반환 받아 옵니다
      //쿼리질의 결과를 반환 받아야 옵니다 
      //1.조회(select) ResultSet executeQuery(String sql) 
      //실행할 쿼리문장을 매게변수로 전달하면 결과를집합을 반환
      // 2.입력,수정,삭제 : int executeUpdate(String sql) 
      //실행할 쿼리문장을 매게변수로 전달하면 쿼리의 실행결과 몇건이 처리 되었는지 반환
      Statement stmt = con.createStatement();
      // select문의 결과집합을 반환
     ResultSet rs = stmt.executeQuery("SELECT * FROM TB_STUDENT");
     
     while (rs.next()){
        String sno = rs.getString(1);
        String dno = rs.getString(2);
        String sname = rs.getString(3);
        String ssn = rs.getString(4);
        String addr = rs.getString(5);
        String absYN = rs.getString(6);
        String coachNo = rs.getString(7);
        System.out.println("%s \t %s \t %s \t %s \t %s \t %s \t %s".formatted(sno, dno, sname, ssn, addr, absYN, coachNo));

       StudentDto dto = new StudentDto(sno, dno, sname, ssn, addr, addr, absYN, coachNo);
       list.add(dto);
     }
      
    } catch (SQLException e) {
      //예외가 발생 했을 경우 프로그램이 종료되지 않도록 try-catch문으로 묶어줌
      System.out.println("학생 목록 조회줄 오류가 발생 하였습니다");
      e.printStackTrace();
     
    }

    return null;
  }

  public static void main(String[] args) {
    //학생 목록을 조회후 리스트로 반환
   StudentDao dao =  new StudentDao();
   List<StudentDto> list = dao.getList();
   System.out.println("학생목록 : ");
   System.out.println(list);

  }

}