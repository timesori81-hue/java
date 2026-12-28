package com.util;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * DB 연결을 담당하는 유틸 클래스
 * - 이 파일에서만 URL / USER / PASSWORD 를 관리합니다.
 * - 실습 환경에 맞게 아래 세 값만 수정하면 됩니다.
 */ 
public class DBUtil {
    // 상수
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/SIS"
            + "?serverTimezone=Asia/Seoul"
            + "&characterEncoding=UTF-8"
            + "&connectTimeout=3000"
            + "&socketTimeout=10000";
    private static final String USER = "USER100";
    private static final String PASSWORD = "1234"; // 본인 MySQL 비밀번호로 수정

    // 클래스가 처음 로딩될 때 딱 한 번만 드라이버를 등록한다
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC 드라이버를 찾을 수 없습니다. 라이브러리 추가를 확인하세요.", e);
        }
    }

    private DBUtil() {
        // 인스턴스화 방지 (유틸 클래스)
    }

    /**
     * 새 DB 연결을 반환한다.
     * 호출한 쪽에서 사용 후 반드시 close() 해야 한다 (try-with-resources 권장).
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {

        try {
            // 1 라이브러리 추가 확인 
            Class.forName("com.mysql.cj.jdbc.Driver");
         System.out.println("라이브러리 로딩 완료!");
         
            //2. 커넥션 생성 - 접속정보
           Connection con =  DriverManager.getConnection(URL, USER, PASSWORD);
           System.out.println(con + "연결 되었습니다");

           //3.쿼리 질의
            String sql = "SELECT * FROM TB_STUDENT";
            Statement stmt = con.createStatement();
            ResultSet rs  =  stmt.executeQuery(sql);
            
            //4. 결과 집합으로 부터 데이터를 읽어오기 
            while (rs.next()){
              String student_no = rs.getString("student_no");
              String department_no = rs.getNString(2);

              System.out.println("학번 : " + student_no);
              System.out.println("학과 번호 : " + department_no);
           }

        } catch (ClassNotFoundException e) {
            System.err.println("라이브러리를 확인해주세요!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("점속정보를 확인해주세요");
            e.printStackTrace();
        }
    }




}
