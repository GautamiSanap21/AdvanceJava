package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="emp2")
public class Employee {
	@Id
	private int empid;
	private String empname;
	private double sal;
	@ManyToMany(fetch = FetchType.LAZY)
	private Set<Project> pset;
	
	public Employee() {
		super();
	}

	
	
	public Employee(int empid, String empname, double sal) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.sal = sal;
	}


	public Employee(int empid, String empname, double sal, Set<Project> pset) {
		super();
		this.empid = empid;
		this.empname = empname;
		this.sal = sal;
		this.pset = pset;
	}



	public int getEmpid() {
		return empid;
	}



	public void setEmpid(int empid) {
		this.empid = empid;
	}



	public String getEmpname() {
		return empname;
	}



	public void setEmpname(String empname) {
		this.empname = empname;
	}



	public double getSal() {
		return sal;
	}



	public void setSal(double sal) {
		this.sal = sal;
	}



	public Set<Project> getPset() {
		return pset;
	}



	public void setPset(Set<Project> pset) {
		this.pset = pset;
	}



	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", empname=" + empname + ", sal=" + sal + "]";
	}
	
	
	
}
