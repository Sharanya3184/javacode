package com.example.test2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext content = new ClassPathXmlApplicationContext("com/example/test2/config.xml");
		Car car = (Car) content.getBean("car");
		System.out.println("Cardealer name:" + car.getName());
		System.out.println("Model types:" + car.getModels());

	}

}
