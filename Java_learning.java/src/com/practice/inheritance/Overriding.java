package com.practice.inheritance;
//override the method from parent class to child class 

class s{
	public void show() {
		System.out.println("Show");
	}
	public void config() {
		System.out.println("Config");
	}
 
}

class q extends s{
	public void config() {
		 System.out.println("Class 2");
	 }

}

public class Overriding {
	public static void main(String[] args) {
		q obj = new q();
		obj.show();
		obj.config();

	}

}
