package com.demo.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class Advice {
	@Before("execution (* com.demo.beans.*.*(..))")
	public void beforeAdvice() {
		System.out.println("Before Advice");
	}
	
	@After("execution (* com.demo.beans.*.*(..))")
	public void afterAdvice() {
		System.out.println("After Advice");
	}
	
	@Around("execution (* com.demo.beans.*.*(..))")
	public Object aroundAdvice(ProceedingJoinPoint jpoint) throws Throwable{
		System.out.println("around advice before function call");
		Object ob = jpoint.proceed();
		System.out.println("around advice after function call");
		return ob;
		
	}
}
