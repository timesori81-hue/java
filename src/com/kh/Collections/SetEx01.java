package com.kh.Collections;

import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class SetEx01 {

  //로또 번호 생성기 printLotto()
  public static void printLotto(){
    Set<Integer> lotto = new TreeSet<>();
    Random random = new Random();
    while (lotto.size() < 6) {
      int i = random.nextInt(45)+ 1;//0~n 미만의 수까지 
      lotto.add(i);
      
    }
    System.out.println(lotto);

  }

  


 public static void main(String[] args) {
  //정적 메서드
 SetEx01.printLotto();

  //Set : 증복을 제거 하여 재정
  Set<Integer> treeSet = new TreeSet<>();
  treeSet.add(1);
  treeSet.add(11);
  treeSet.add(5);
  treeSet.add(50);
  treeSet.add(3);
  treeSet.add(1);
  treeSet.add(1);

  System.out.println(treeSet.size());
  System.out.println(treeSet);
  

 }
}
