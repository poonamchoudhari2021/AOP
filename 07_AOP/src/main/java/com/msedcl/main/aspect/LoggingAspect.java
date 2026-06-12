package com.msedcl.main.aspect;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

//@Component
@Aspect
public class LoggingAspect {
	@Pointcut("execution(void com.msedcl.main.service.UserService.createUser(String))")
	public void logging()
	{}
	
	@Around("logging()")
	public void logAround(ProceedingJoinPoint procedingJoinPoint) throws Throwable {
		System.out.println("[Around] advice called before method execution start");
		//call actual function
		procedingJoinPoint.proceed();
		System.out.println("[Around] advice called after method execution end");

		
	}
     @Before("logging()")
	//@Before("execution(void com.msedcl.main.service.UserService.createUser(String))")
	//@Before("execution(* com.msedcl.main.service.*.*(..))")
  public void logBefore(JoinPoint joinPoint) {
	  System.out.println("[BEfore] advice called for method ::"+joinPoint.getSignature().getName());
	  
  }
	@After("logging()")
	//@After("execution(void com.msedcl.main.service.UserService.createUser(String))")
	//@Before("execution(* com.msedcl.main.service.*.*(..))")
  public void logAfter() {
	  System.out.println("[After] advice called");
	  
  }
}
