package com.example.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/example/test/Config.xml");
	    Sample hospital = (Sample) context.getBean("hospital");
		System.out.println("Employee name:" + hospital.getName());
		System.out.println("Employee Department:" + hospital.getDepartments());

	}

}
