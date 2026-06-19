package com.example.shoppingcart;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/example/shoppingcart/Config.xml");
		Shopping shopping = (Shopping) context.getBean("shopping");
		System.out.println(shopping);
	}

}
