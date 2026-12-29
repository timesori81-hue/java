package com.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dto.DepartmentDto;
import com.util.ConnectionUtil;

public class DepartmentDao {
  public  List  <DepartmentDto> getList(){
    List<DepartmentDto> list = new ArrayList<>();
    Connection con = ConnectionUtil.getConnection();
    try {
      Statement stmt = con.createStatement();
      ResultSet rs = stmt.executeQuery("SELECT * FROM tb_department");
     while (rs.next()) {
        DepartmentDto dto = new DepartmentDto(rs.getString(1),
            rs.getString(2),
            rs.getString(3),
            rs.getString(4),
            rs.getInt(5));
       
       list.add(dto);

      } 
    } catch (SQLException e) {
      
      e.printStackTrace();
    }

    return list;

  }

  // 학과정보 추가
  public int insert(DepartmentDto dto) {
    int res = 0;
    String sql = "INSERT INTO TB_DEPARTMENT VALUES ('%s', '%s', '%s', '%s', %d)"
        .formatted(
            dto.getDepartmentNo(),
            dto.getDepartmentName(),
            dto.getCategory(),
            dto.getOpenYN(),
            dto.getCapacity()
        );
        System.out.println("sql =============" + sql);
    // 자원을 사용후 자동으로 반납 해줌
    try (
        Connection con = ConnectionUtil.getConnection();
        Statement stmt = con.createStatement()
    ) {
      // 입력결과 몇건이 영향을 받았는지 반환
      res = stmt.executeUpdate(sql);
    } catch (Exception e) {
      System.out.println("입력중 예외가 발생 했습니다.");
      e.printStackTrace();
    }

    return res;
  }

  public static void main(String[] args) {
    DepartmentDao dao = new DepartmentDao();
    DepartmentDto dto = new DepartmentDto("011", "사회과학과", "인문사회", "Y", 30);
    int res = dao.insert(dto);
    System.out.println(res + "건 입력 되었습니다.");
  }
}