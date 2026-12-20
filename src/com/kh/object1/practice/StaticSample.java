package com.kh.object1.practice;

public class StaticSample {
    public static String value;

    public StaticSample() {
    }

    public static String getValue() {
        return value;
    }

    public static void setValue(String value) {
        StaticSample.value = value;
    }

    // 대문자로 변경
    public static void toUpper() {
        value = value.toUpperCase();
    }

    // index 위치의 문자를 c로 변경
    public static void setChar(int index, char c) {
        char[] arr = value.toCharArray();
        arr[index] = c;
        value = String.valueOf(arr);
    }

    public static int valueLength() {
        return value.length();
    }

    public static String valueConcat(String str) {
        return value + str;
    }

    public static void main(String[] args) {
        System.out.println("hello".charAt(1));
        System.out.println("hello".replace('e', 'o'));
        value = "hello";
        setChar(2, 'o');
        System.out.println(value);
    }
}