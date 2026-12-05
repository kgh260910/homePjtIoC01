package com.home;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext ctx =
				new GenericXmlApplicationContext("classpath:applicationContext.xml");
		
		Walk walk = ctx.getBean("walk", Walk.class);
		
		walk.move();
	

	}

}
