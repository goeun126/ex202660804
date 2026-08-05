package com.offce.example;

public class DataType {
	public static void main(String[] args) {
		System.out.println("This class is DataType");
		
		/*
		 * 데이터 타입(Data Type) == 자료형
		 * 데이터 타입이란, 메모리에 데이터가 저장될떄 데이터에 따라서 할당 받는 메모리 크기가 다름
		 * 예를 들어 정수는 1~8byte,실수 4~8byte의 크기가 할당됨.
		 * 데이터에 따라서 메모리 크기는 달리하는 이유는 메모리를 효율적으로 사용하기 위해서임
		 * 
		 * [참고]
		 * 데이터 타입의 진정한 의미
         * 위에서는 데이터 타입을 가급적 쉽게 설명하기 위해서 메모리 크기에 따른 데이터 구분이라고 하고
         * 사실 데이터 타입은 메모리 크기뿐만 아니라 데이터의 저장 방식, 속성, 관련 명령 등에 따른 데이터 구분임.
         *  이 모든 것을 학습하는 불가능하고 향휴 프로그래밍 언어를 학습하다 보면 자연스럽게 알 수 있는 내용.
		 */
		
		// byte
		byte num = -128;
		System.out.println("num:"+num);
		
		num = 127;
		System.out.println("num:"+num);
		
		// short
		short numShort = -32768;
		System.out.println("numShort: " + numShort);
		
		numShort = 32767;
		System.out.println("numShort: " + numShort);
		
		// int
		int numInt = -2147483648;
		System.out.println("numInt: " + numInt);
		
		numInt = 2147483647;
		System.out.println("numInt: " + numInt);
		
		// long
		long numLong = -9223372036854775808L;
		System.out.println("numLong: " + numLong);
		
		numLong = 9223372036854775807L;
		System.out.println("numLong: " + numLong);
		
		// byte num = 125;
		
		/*
		 * 실수 데이터 타입(부동소수)
		 * float		4byte
		 * double
		 */
		
		float numFloat = 3.14f;
		System.out.println("numFloat: " + numFloat);
		
		double numDouble = 3.14;
		System.out.println("numDouble: " + numDouble);
		
		float num1 = 3.14159265358979323846264338327950288f;
		double num2 = 3.14159265358979323846264338327950288d;
		
		System.out.println("num1: " + num1);
		System.out.println("num2: " + num2);
		
		// 논리형 데이터 타입 == 논리형
		// boolean		1byte
		
		boolean flag = true;
		System.out.println("flag: " + flag);
		
		flag = false;
		System.out.println("flag: " + flag);
		
		// 문자 데이터 타입 == 챠(char)
		// java 에서는 python이나 javascript와 달리 문자와 문자열을 엄격하게 구분 함.
		// char 	2byte
		
		char ch = 'a';
		System.out.println("ch: " + ch);
		
		ch = 'b';
		System.out.println("ch: " + ch);
		
		// 빈(empty)문자, 공백(space)문자
		// 빈(empty)문자: 말 그대로 아무것도 없는문자 -----> ''
		// 공백(space)문자: 말그대로 문자 -------> ' '
		
//		char myChar = '';
		char myChar = ' ';
		System.out.println("myChar: " + myChar);
		
		char char1 = 'A';
		System.out.println("char1: " + char1);
		
		int unicodel = char1;
		System.out.println("unicodel: " + unicodel);
		
		char char2 = 'ㄱ';
		System.out.println("char1: " + char1);
		
		int unicode2 = char2;
		System.out.println("unicode2: " + unicode2);
		
		
		char char3 = 'ㄱ';
		int unicode3 = char3;
		System.out.println("unicode3: " + unicode3);
		
		
		// 문자열 데이터 타입
		// string 	할당된 메모리 공간을 지정할 수 없음
		
		String str1 = "Hello";
		System.out.println("str1: " + str1);
		
		String str2 = "Hello";
		//String str2 = new String("Hello");
		
		str2 = "GOOD";
		System.out.println("str2: " + str2);
		
		// 랩퍼(Wrapper) 클래스
		// java는 '객체지향언어'임. 객체를 적극적으로 이용해야함
		// 즉 객체로 시작해서 객체로 끝내야함.
		
		// 기초데이터 VS 객체데이터(레퍼런스) 타입
		
		// int ----> Integer
		
		int num_= 10;
		
		Integer integer = Integer.valueOf(10);
		System.out.println("integer: " + str2);
		
		System.out.println("integer: " + integer.MIN_VALUE);
		System.out.println("integer: " + integer.MAX_VALUE);
		
	}
}
