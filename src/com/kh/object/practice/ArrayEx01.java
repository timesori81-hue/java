package com.kh.object.practice;

import java.util.Arrays;

public class ArrayEx01 {
   public static void main(String[] args) {
    // new int [방의 갯수]
    //int타입을 담을수 있는 공관 6개가 만들어 짐
    //배열을 선언하때 []는 타입의 붙힐수 있고 변수명에 붙일수 있다

    //증복된 이름으로 변수 선언 할 수 없다
    int[] lotto = new int[6];
    int lotto1[] = new int[6];

    //반복문의 종류는 여러가지가 있다
    for(int i=0;i<lotto.length;i++){
      //System.out.println("i " +i);
      //임이의 수를 추축하여 배열에 지정
      lotto[i] =  (int)(Math.random()*45 + 1);
      System.out.print( lotto[i] + " " );
    }
       
    //배열의 값을 출력
    System.out.print( Arrays.toString(lotto) );//[값,값...]
    //기본 반목문
    for(int i=0;i<lotto.length;i++){
      System.out.print( lotto[i] + " " );
    }
    //향상된 for문
    //lotto처럼 반복이 가능 요소의 경우,요소를 하나씩 꺼내서 변수의 저장 하고 반복문을 실행한다
    //배열의 0번부터 끝방까지 순히
    for( int num : lotto){
      System.out.print( num + " " );

    }

    Arrays.stream(lotto).forEach(num ->{
      System.out.print( num + " ");


    });

  }
      
    

}
