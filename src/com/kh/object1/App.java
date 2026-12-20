package com.kh.object1;

import com.kh.object1.practice.StaticSample;

public class App {
    public static void main(String[] args) {
        // static 메서드는 객체 생성 없이 클래스이름.메서드()로 사용
        System.out.println("value : " + StaticSample.getValue());
        System.out.println("--------------------");

        StaticSample.setValue("Java");
        System.out.println("value : " + StaticSample.getValue());

        StaticSample.toUpper();
        System.out.println("value : " + StaticSample.getValue());

        System.out.println("value 길이 : " + StaticSample.valueLength());

        System.out.println(StaticSample.valueConcat("PROGRAMMING"));

        StaticSample.setChar(0, 'C');
        System.out.println("value : " + StaticSample.getValue());
    }
}