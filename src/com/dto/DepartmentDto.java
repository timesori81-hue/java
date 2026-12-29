package com.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * 학과 정보를 닫는 객체
 * DTO 데이터베이스에 연동된 필드
 * SETTER GETTER 메서드를 이용해서 데이터를 초기화
 * DepartmentDto
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {

    private String departmentNo;
    private String departmentName;
    private String category;
    private String openYN;
    private int capacity;
}