package com.practice.polymorphism;


//overriding we using here we can use extend and create new obj from parent class to child class created with that we'll call


 class j{
	public void show() {
		System.out.println("In class j");
	}
}
 class i extends j{
	public void show() {
		System.out.println("In class i ");
	}
 }
 class f extends i{
	 public void show() {
		 System.out.println("In class k");
	 }
 }
public class form {
	public static void main(String[] args) {
		
		j obj = new j();
		obj.show();
		
		obj = new i();
		obj.show();
		
		obj = new f();
		obj.show();
		
	}

}
