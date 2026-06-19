package com.practice.inheritance;

public class Main_method {

	public static void main(String[] args) {
		Thar t1 =new Thar();
		
		t1.color="Black";
		t1.speed=120;
		
		t1.drive();
		t1.Break();
		
		System.out.println(t1.color);
		System.out.println(t1.speed);
	}
	
}


