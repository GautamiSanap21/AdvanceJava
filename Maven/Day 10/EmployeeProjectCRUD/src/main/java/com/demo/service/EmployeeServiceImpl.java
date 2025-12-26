package com.demo.service;

import java.util.Scanner;

import com.demo.beans.*;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl implements EmployeeService {

	private EmployeeDao edao;
	
	public EmployeeServiceImpl() {
		edao = new EmployeeDaoImpl();
	}
	public boolean addNewEmployee() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter employee id : ");
		int empid = sc.nextInt();
		System.out.println("Enter employee name : ");
		String empname = sc.next();
		System.out.println("Enter employee salary: ");
		double sal = sc.nextDouble();
		Employee e = new Employee(empid,empname,sal);
		
		return edao.save(e);
		
	}

}
