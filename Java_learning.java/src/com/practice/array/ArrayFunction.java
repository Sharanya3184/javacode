package com.practice.array;

import java.util.Arrays;

public class ArrayFunction {
	public static void main(String[] args) {
		int a[] = {1,2,3};
//		Arrays.sort(a);
//		System.out.println(Arrays.toString(a));
		
		
		int b[] = Arrays.copyOf(a, 15);
//		Arrays.fill(b, 7);
//		System.out.println(Arrays.toString(b));
		System.out.println(Arrays.equals(a, b));
	}
}
