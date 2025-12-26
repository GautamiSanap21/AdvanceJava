package com.demo.beans;

import java.time.LocalDate;

public class Employee {
	private int empid;
	private String ename;
	private double sal;
	private LocalDate ldt;
	
	
	public Employee() {
		super();
	}


	public Employee(int empid, String ename, double sal, LocalDate ldt) {
		super();
		this.empid = empid;
		this.ename = ename;
		this.sal = sal;
		this.ldt = ldt;
	}


	public int getEmpid() {
		return empid;
	}


	public void setEmpid(int empid) {
		this.empid = empid;
	}


	public String getEname() {
		return ename;
	}


	public void setEname(String ename) {
		this.ename = ename;
	}


	public double getSal() {
		return sal;
	}


	public void setSal(double sal) {
		this.sal = sal;
	}


	public LocalDate getLdt() {
		return ldt;
	}


	public void setLdt(LocalDate ldt) {
		this.ldt = ldt;
	}


	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", ename=" + ename + ", sal=" + sal + ", ldt=" + ldt + "]";
	}
	
	
	
}
