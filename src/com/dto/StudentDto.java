package com.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/*
  DTO(Data Trans Object)
  데이터를 담는 그릇과 같은 역할
  -필드와 setter , getter 메서드를 가지고 있다 
  - 데이터를 전달 하기 위해 사용하는 순수 데이터 객체
*/
@Data
@AllArgsConstructor
public class StudentDto {
  private String studentNo;
  private String departmentNo;
  private String studentName;
  private String studentSsn;
  private String studentAddress;
  private String entranceDate;
  private String absenceYN;
  private String coachProfessorNo;
}
