package com.demo.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class User {
	@Value("Abc")
	private String name;

	public User() {
		super();
	}
	
	public User(String name) {
		super();
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "User [name=" + name + "]";
	}

	public void m1() {
		System.out.println("in m1 method");
	}
	
	public int m2(int x) {
		System.out.println("in m2 method");
		return x+10;
	}

	
}
