package com.offce.example;

public class VariableCls {

	//변수
	
	/*
	 * 컴퓨터 프로그램에서 숫자, 문자 등과 같은 데이터를 저장하고 관리하는 방법에 대해서 학습
	 * 모든 컴퓨터 프로그래밍 언어는 데이터 효율적으로 관리하기 위한 다양한 방법을 가지고 있음
	 * 그중 변수를 이용한 데이터 관리는 데이터를 효율적으로 관림하기 위한 기초임.
	 */
	public static void main(String[] args) {
		// python
		// num = 10
		
		//javascript
		//let num = 10
		
		//java
		int num1;
		num1 = 10;
		
		/*
		 * '=': 할당 연산자 라고 함, 수학에서는 좌변과 우변이 같다 라고 하나,
		 * 프로그램에서는 우변의 값을 좌변에 할당(대입)하는 연산자 임. '같다' 라는 의미가 아님.
		 */
		
		System.out.println(num1);
		
		/*
		 * java 응용 프로그램에서 메모리 주소를 꼭 알고있지않아도 됨. / 자바에서는 메모리를 직접 관리 하지않아서 않기 때문.
		 * 메모리관리는 JVM이 대신 관리함.
		 */
		
		/*
		 * 변수 이름작명 규칙
		 * 1. 일반적으로 소문자로 한다.
		 * int money = 100; ----> O
		 * int Money = 100; ----> x
		 * 
		 * 2. 변수명은 일반적으로 영문으로 함
		 * int myMoney = 100; --->O
		 * int 나의돈 = 100; --->X
		 * 
		 * 3. 변수명은 데이터의 의미를 쉽게 파악할수있게 만들어야함.
		 * 
		 * 4. 2개 이상의 단어가 조합된 경우 낙차(camel)표기법을 사용해야함.
		 * 
		 */
		
		/*
		 * 변수 데이터 변셩
		 * 변수는 '변하는 수'를 뜻함
		 * 데이터 변경은 언제든지 가능
		 * 변경시에는 데이터 타입을 명시 하지않음.
		 */
		
		int score = 90;
		
		System.out.println("score:"+score);
		
		score = 100;
		System.out.println("score:"+score);
		
		/*
		 * 데이터 복사
		 * 변수의 데이트를 복사 항수있음
		 */
		int number1 = 10;
		int number2;
		
		System.out.println("number1:"+number1);
//		System.out.println("number2:"+number2);
		
		number2 = number1;
		
		System.out.println("number1:"+number1);
		System.out.println("number2:"+number2);
		
		
		
	}
	
}
