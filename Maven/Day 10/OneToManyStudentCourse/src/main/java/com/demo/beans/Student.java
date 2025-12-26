package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Student")
public class Student {
	@Id
	private int studid;
	private String sname;
	private LocalDate startdate;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cid")
	private Course course;

	public Student() {
		super();
	}

	public Student(int studid, String sname, LocalDate startdate, Course course) {
		super();
		this.studid = studid;
		this.sname = sname;
		this.startdate = startdate;
		this.course = course;
	}

	public int getStudid() {
		return studid;
	}

	public void setStudid(int studid) {
		this.studid = studid;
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
		return "Student [studid=" + studid + ", sname=" + sname + ", startdate=" + startdate + ", course=" + course + "]";
	}

}
