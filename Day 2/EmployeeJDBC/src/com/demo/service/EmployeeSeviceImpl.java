package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import com.demo.beans.*;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;

public class EmployeeSeviceImpl implements EmployeeService {
	private EmployeeDao edao;
	
	public EmployeeSeviceImpl() {
		edao = new EmployeeDaoImpl();
	}

	@Override
	public boolean addNewProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id");
		int empid = sc.nextInt();
		System.out.println("Enter name");
		String ename = sc.next();
		System.out.println("Enter salary");
		double sal = sc.nextDouble();
		System.out.println("Enter joining date");
		String jdt = sc.next();
		LocalDate ldt = LocalDate.parse(jdt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		Employee e = new Employee(empid,ename,sal,ldt);
		return edao.save(e);
	}

}
