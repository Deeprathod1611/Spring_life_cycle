package com.example.demo;

import org.springframework.cglib.transform.AbstractClassFilterTransformer;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {

		AbstractApplicationContext ac =new ClassPathXmlApplicationContext("Bean.xml");
		Airoplain ai=ac.getBean(Airoplain.class);
		System.out.println(ai.toString());
		
	     ac.registerShutdownHook();
	
	}
	
}
