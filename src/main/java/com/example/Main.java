package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(AppConfig.class);

		System.out.println("---------------------------------");

		Workplace workplace = context.getBean(Workplace.class);
		workplace.printInfo();

		System.out.println("---------------------------------");

		context.close();
	}
}