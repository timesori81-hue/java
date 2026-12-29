package com.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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