package com.msedcl.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Scope;

import com.msedcl.main.aspect.LoggingAspect;
import com.msedcl.main.service.UserService;

@Configuration
//@ComponentScan(basePackages = "com.msedcl.main")
@EnableAspectJAutoProxy
public class SpringConfiguartion {

	@Bean
	UserService getUserService() {
	System.out.println("SpringConfiguartion class -getUserServices()");
	return new UserService();
	}
	
	@Bean
	UserService getUserService1() {
	System.out.println("SpringConfiguartion class -getUserServices()");
	return new UserService();
	}
	
	@Bean
	LoggingAspect getLoggingAspect() {
	System.out.println("SpringConfiguartion class -getLoggingAspect()");
	return new LoggingAspect();
}
}
