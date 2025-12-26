package com.demo.service;

import java.util.Scanner;
import com.demo.beans.*;
import com.demo.dao.ProjectDao;
import com.demo.dao.ProjectDaoImpl;

public class ProjectServiceImpl implements ProjectService{

	private ProjectDao pdao;
	
	
	public ProjectServiceImpl() {
		pdao = new ProjectDaoImpl();
	}


	public void addNewProject() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter project id: ");
		int pid = sc.nextInt();
		System.out.println("Enter project name: ");
		String pname = sc.next();
		System.out.println("Enter duration: ");
		int duration = sc.nextInt();
		Project p = new Project(pid,pname,duration);
		pdao.save(p);
	}

}
