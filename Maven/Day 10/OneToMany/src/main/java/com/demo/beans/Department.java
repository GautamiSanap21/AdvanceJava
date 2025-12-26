package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="dept11")
public class Department {
	@Id
	private int deptid;
	private String deptname;
	private String deptloc;
	@OneToMany(mappedBy = "dept")
	private Set<Employee> eset;
	
	public Department() {
		super();
	}

	public Department(int deptid, String deptname, String deptloc) {
		super();
		this.deptid = deptid;
		this.deptname = deptname;
		this.deptloc = deptloc;
	}
	

	public int getDeptid() {
		return deptid;
	}

	public void setDeptid(int deptid) {
		this.deptid = deptid;
	}

	public String getDeptname() {
		return deptname;
	}

	public void setDeptname(String deptname) {
		this.deptname = deptname;
	}

	public String getDeptloc() {
		return deptloc;
	}

	public void setDeptloc(String deptloc) {
		this.deptloc = deptloc;
	}

	public Set<Employee> getEset() {
		return eset;
	}

	public void setEset(Set<Employee> eset) {
		this.eset = eset;
	}

//	@Override
//	public String toString() {
//		return "Department [deptid=" + deptid + ", deptname=" + deptname + ", deptloc=" + deptloc + "]";
//	}

	@Override
	public String toString() {
		return "Department [deptid=" + deptid + ", deptname=" + deptname + ", deptloc=" + deptloc + ", eset=" + eset
				+ "]";
	}
	
	
	
	
	
}
