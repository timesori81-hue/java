package com.kh.inherit;

import java.util.Arrays;

import com.bmi.util.ScannerUtil;
import com.kh.inherit.practice.Employee;

public class App {

    // 직원 만들기
    static Employee make(String name, int age, double height, double weight, int salary, String dept) {
        Employee e = new Employee();
        e.setName(name);
        e.setAge(age);
        e.setHeight(height);
        e.setWeight(weight);
        e.setSalary(salary);
        e.setDept(dept);
        return e;
    }

    public static void main(String[] args) {
        Employee emp = make("박보검", 28, 180.3, 72.0, 10000000, "영업부");
        System.out.println(emp.toString());
        System.out.println(emp); // toString() 자동 호출
        System.out.println("==========");

        Employee[] empArr = new Employee[5];
        empArr[0] = emp;
        empArr[1] = make("강동원", 40, 186.0, 75.0, 20000000, "기획부");

        for (Employee e : empArr) {
            if (e == null) break;
            System.out.println(e);
        }
        System.out.println("==========");

        int n = 2; // 다음에 넣을 위치
        while (true) {
            String name = ScannerUtil.getString("이름");
            int age = (int) ScannerUtil.getDouble("나이");
            double height = ScannerUtil.getDouble("키");
            double weight = ScannerUtil.getDouble("몸무게");
            int salary = (int) ScannerUtil.getDouble("급여");
            String dept = ScannerUtil.getString("부서");

            empArr[n] = make(name, age, height, weight, salary, dept);
            System.out.println(Arrays.toString(empArr));
            n++;

            if (empArr.length <= n) {
                System.out.println("저장 공간이 부족합니다.");
                System.exit(0);
            }

            String res = ScannerUtil.getString("계속하시겠습니까?(y/n)");
            if (!res.equalsIgnoreCase("y")) {
                System.out.println(res);
                System.exit(0);
            }
        }
    }
}