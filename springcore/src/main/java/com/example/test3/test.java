package com.example.test3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
	public static void main(String[] args) {
		ApplicationContext content = new ClassPathXmlApplicationContext("com/example/test3/config.xml");
		Customer customer = (Customer) content.getBean("customer");
		System.out.println(customer);
	}

}
