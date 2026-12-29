package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.dto.StudentDto;
import com.util.ConnectionUtil;

/**
 * DAO : 등록, 수정, 삭제, 조회
 */
public class StudentDao {

    // 학생 목록 조회
    public List<StudentDto> getList() {
        List<StudentDto> list = new ArrayList<>();

        try {
            Connection con = ConnectionUtil.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM TB_STUDENT");

            while (rs.next()) {
                String sno = rs.getString("STUDENT_NO");
                String dno = rs.getString("DEPARTMENT_NO");
                String sname = rs.getString("STUDENT_NAME");
                String ssn = rs.getString("STUDENT_SSN");
                String addr = rs.getString("STUDENT_ADDRESS");
                String entranceDate = rs.getString("ENTRANCE_DATE");
                String absYN = rs.getString("ABSENCE_YN");
                String coachNo = rs.getString("COACH_PROFESSOR_NO");

                System.out.println("%s \t %s \t %s \t %s \t %s \t %s \t %s \t %s"
                        .formatted(sno, dno, sname, ssn, addr, entranceDate, absYN, coachNo));

                StudentDto dto = new StudentDto(sno, dno, sname, ssn, addr, entranceDate, absYN, coachNo);
                list.add(dto);
            }
        } catch (SQLException e) {
            System.out.println("학생 목록 조회중 오류가 발생 하였습니다");
            e.printStackTrace();
        }
        return list;
    }

    // 학생 등록
    public int insertStudent(StudentDto dto) {
        int res = 0;
        String sql = "INSERT INTO TB_STUDENT VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = ConnectionUtil.getConnection();
            PreparedStatement pstmt = con.prepareStatement(sql);

            pstmt.setString(1, dto.getStudentNo());
            pstmt.setString(2, dto.getDepartmentNo());
            pstmt.setString(3, dto.getStudentName());
            pstmt.setString(4, dto.getStudentSsn());
            pstmt.setString(5, dto.getStudentAddress());
            pstmt.setString(6, dto.getEntranceDate()); // 예: "2026-03-02"
            pstmt.setString(7, dto.getAbsenceYN());
            pstmt.setString(8, dto.getCoachProfessorNo());

            res = pstmt.executeUpdate(); // 1이면 성공
        } catch (SQLException e) {
            System.out.println("학생 등록중 오류가 발생 하였습니다");
            e.printStackTrace();
        }
        return res;
    }

    public static void main(String[] args) {
        StudentDao dao = new StudentDao();
        List<StudentDto> list = dao.getList();
        System.out.println("학생목록 : ");
        System.out.println(list);
    }
}