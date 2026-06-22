package com.htc.bms.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Aspect
@Component
public class LoggingAspect {

	//Simple Logging Facade for Java(SLF4J)--->Logging abstraction interface
	
	// Logger
	private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);
	
	// Executes BEFORE all service methods
	@Before("execution(* com.htc.bms.service.impl.*.*(..))")
	public void logBeforeMethodExecution(JoinPoint joinPoint) {
		System.out.println("Entering method: " + joinPoint.getSignature().getName());

		log.info("Entering method: {}", joinPoint.getSignature().getName());
	}
	
	// Executes AFTER successful execution
	@AfterReturning("execution(* com.htc.bms.service.impl.*.*(..))")
	public void logAfterMethodExecution(JoinPoint joinPoint) {
		System.out.println("Exiting method: " + joinPoint.getSignature().getName());
		log.info("Method executed successfully :{}", joinPoint.getSignature().getName());
	}
	
	  // After exception occurs
	@AfterThrowing(pointcut="execution(* com.htc.bms.service.impl.*.*(..))",throwing="exception")
	public void logAfterMethodThrowsException(JoinPoint joinPoint,Exception exception) {
		
		log.error("Exception in method {} | message :{}",joinPoint.getSignature().getName(),exception.getMessage());
	}
	
	
}
