package com.demo.beans;

import java.time.LocalDate;

public class Student {

	private int sid;
	private String sname;
	private LocalDate startdate;
	private Course course;
	
	
	public Student() {
		super();
	}


	public Student(int sid, String sname, LocalDate startdate, Course course) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.startdate = startdate;
		this.course = course;
	}


	public int getSid() {
		return sid;
	}


	public void setSid(int sid) {
		this.sid = sid;
	}


	public String getSname() {
		return sname;
	}


	public void setSname(String sname) {
		this.sname = sname;
	}


	public LocalDate getStartdate() {
		return startdate;
	}


	public void setStartdate(LocalDate startdate) {
		this.startdate = startdate;
	}


	public Course getCourse() {
		return course;
	}


	public void setCourse(Course course) {
		this.course = course;
	}


	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", startdate=" + startdate + ", course=" + course + "]";
	}
	
	
}
