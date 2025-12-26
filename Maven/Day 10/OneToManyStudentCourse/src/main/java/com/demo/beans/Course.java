package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="Course")
public class Course {
	@Id
	private int courseid;
	private String cname;
	private String domain;
	@OneToMany(mappedBy="course")
	Set<Student> sset;

	public Course() {
		super();
	}

	public Course(int courseid, String cname, String domain, Set<Student> eset) {
		super();
		this.courseid = courseid;
		this.cname = cname;
		this.domain = domain;
		this.sset = sset;
	}

	public Course(int courseid, String cname, String domain) {
		super();
		this.courseid = courseid;
		this.cname = cname;
		this.domain = domain;
	}

	public int getCourseid() {
		return courseid;
	}

	public void setCourseid(int courseid) {
		this.courseid = courseid;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public String getDomain() {
		return domain;
	}

	public void setDomain(String domain) {
		this.domain = domain;
	}

	public Set<Student> getEset() {
		return sset;
	}

	public void setEset(Set<Student> eset) {
		this.sset = sset;
	}

	@Override
	public String toString() {
		return "Course [courseid=" + courseid + ", cname=" + cname + ", domain=" + domain + ", sset=" + sset + "]";
	}
	
	
	
	
}
