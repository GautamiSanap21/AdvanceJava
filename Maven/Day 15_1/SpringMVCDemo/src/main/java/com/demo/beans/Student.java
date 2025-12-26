package com.demo.beans;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class Student {
	private int studid;
	private String studname;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dob;
	private int marks;
	private int courseid;
	
	public Student() {
		super();
	}

	public Student(int studid, String studname, LocalDate dob, int marks, int courseid) {
		super();
		this.studid = studid;
		this.studname = studname;
		this.dob = dob;
		this.marks = marks;
		this.courseid = courseid;
	}

	public int getStudid() {
		return studid;
	}

	public void setStudid(int studid) {
		this.studid = studid;
	}

	public String getStudname() {
		return studname;
	}

	public void setStudname(String studname) {
		this.studname = studname;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public int getCourseid() {
		return courseid;
	}

	public void setCourseid(int courseid) {
		this.courseid = courseid;
	}

	@Override
	public String toString() {
		return "Student [studid=" + studid + ", studname=" + studname + ", dob=" + dob + ", marks=" + marks
				+ ", courseid=" + courseid + "]";
	}
	
	
}
