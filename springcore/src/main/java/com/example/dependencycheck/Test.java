package com.example.dependencycheck;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import org.springframework.context.ApplicationContext;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/example/dependencycheck/Config.xml");
		Prescription prescription = (Prescription) context.getBean("prescription");
		System.out.println(prescription);
        
	}

}
