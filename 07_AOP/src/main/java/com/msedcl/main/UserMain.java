package com.msedcl.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.service.UserService;
import com.msedcl.main.config.SpringConfiguartion;

public class UserMain {
	public static void main(String[] args) {
		System.out.println("main start");

		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(
				SpringConfiguartion.class);

		UserService userService = applicationContext.getBean(UserService.class);

		userService.createUser("Reema");

		applicationContext.close();
		System.out.println("main end");
	}
}
