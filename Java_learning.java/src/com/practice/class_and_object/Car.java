package com.practice.class_and_object;

//create a class
public class Car{
	String color;
	int speed;
	
	//Method (function)
	void drive() {
		System.out.println("car is moving");
	}


//(Main class)
	 public static void main(String[] args) {
		 
		 //create obj of car
		Car myCar = new Car();
		
		//assign value
		myCar.color="red";
		myCar.speed=100;
		
		myCar.drive();
		
		System.out.println(myCar.color);
		System.out.println(myCar.speed);
	}
	

}
