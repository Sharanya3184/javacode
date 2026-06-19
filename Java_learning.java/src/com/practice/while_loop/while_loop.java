package com.practice.while_loop;

import java.util.Scanner;

public class while_loop {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num = 1;
		do {
			System.out.println("Enter the number");
			int num2 = sc.nextInt();
			num++;
		} while (num>= 10);

//		while (num >= 1) {
//			System.out.println("Enter the number");
//			int num2 = sc.nextInt();
//
//		}
	}
}
