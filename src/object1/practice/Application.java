package object1.practice;

public class Application {
public static void main(String[] args) {
  //static키워드가 붙어 있는 정적 멤버의 경우
  //생성하지 않고 사용할수 있다
  System.out.println(StaticSample.getValue());
  System.out.println("=================");
  



  // StaticSample 클래스 변수인 value를 “Java”로 초기화 후 출력
  StaticSample.setValue("java");
  System.out.println("value:" + StaticSample.getValue());
  // toUpper 메소드 실행을 통해 대문자로 변경 후 출력
  StaticSample.toUpper();
  System.out.println(StaticSample.getValue());
  // valueLength 메소드 실행을 통해 길이 출력
  System.out.println( StaticSample.getValue());
  // valueConcat 메소드 실행을 통해 “PROGRAMMING” 문자열 합친 후 출력
 
 
  System.out.println(StaticSample.getValue());
  // setChar 메소드 실행을 통해 “J”를 “C”로 변경 후 출력
  StaticSample.setChar(0, 'C');
  System.out.println(StaticSample.getValue());




}
}
