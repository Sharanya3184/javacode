package com.practice.inheritance;

//In this we use super and this method refer to the current class object,
//And super It is used when a class inherits another class

class A{
	public A()
	{
		super();
		System.out.println("class A");
	}
	
	public A(int n)
	{
		super();
		System.out.println("in class A int");
	}
	
}

class B extends A{
	public B()
	{
		System.out.println("Class B");
	}
	public B(int n) {
		this();
		System.out.println("class B int ");
		
	}
}

public class Example{
	public static void main(String[] args) {
		
		B obj = new B(7);
		
	}
}