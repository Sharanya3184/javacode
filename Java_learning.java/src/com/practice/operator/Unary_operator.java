package com.practice.operator;

public class Unary_operator {
	public static void main(String[] args) {
		int a = 12, b = 2;
		int result, result1;

		System.out.println(a);
		
		
		result = a++;
		System.out.println("Before increment:" + result);
		
		
		result = ++b;
		System.out.println("After increment:" + result);

		result1 = a--;
		System.out.println("Before decremental:"+result1);
		
		result1 = --b;
		System.out.println("After decremental:"+ result1);

	}

}
