package com.example.test4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext content = new ClassPathXmlApplicationContext("com/example/test4/config.xml");
		Language language = (Language) content.getBean("language");
		System.out.println(language);
		
	}

}
