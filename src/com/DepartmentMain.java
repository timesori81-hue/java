package com;

import java.util.List;

import com.bmi.util.ScannerUtil;
import com.dao.DepartmentDao;
import com.dto.DepartmentDto;

public class DepartmentMain {
  public static void main(String[] args) {
    DepartmentDao dao = new DepartmentDao();
    //무한반복
    while (true) {
      //메인 출력후 사용자의 이름 대기 
      printMenu();
      //사용자가 메뉴 입력
      //대문자로 시작하면객체타입을 의미
     double menu = ScannerUtil.getDouble("메뉴 : ");
  
     if(menu ==1.0){
       System.out.println("===학과 목록 조회");
        List<DepartmentDto> list =  dao.getList();
        System.out.println(list);
      }else if(menu == 2.0){
        System.out.println("===학과 등록");
        //학과 정보 입력받기
        String no = ScannerUtil.getString("학과 번호 :");
        String name = ScannerUtil.getString("이름 : ");

        //학과정보를 테이블에 등록
       DepartmentDto dto = new DepartmentDto(no, name, null, "Y", 30);
       int res =  dao.insert(dto);
        System.out.println(res + "건 등록 되었습니다");
      }  else if(menu ==3.0 ){
        System.out.println("===학과 삭제");
      }else if(menu == 9.0 ){
        System.out.println("===프로그램 종료");
        System.exit(0);
       }
      
    }




  }

  private static void printMenu() {
    System.out.println("""
      학사관리 시스템에 오신걸 환영합니다
      1.학과 목록 조회
      2.학과 목록
      3.학과 삭제
      4.프로그램 종료
      """);
  }
}
