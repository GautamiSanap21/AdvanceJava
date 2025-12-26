package com.demo.beans;

public class Faculty {
	private int  fid;
	private String fname;
	private Skill skill;
	private Address addr;
	
	public Faculty() {
		super();
	}

	public Faculty(int fid, String fname, Skill skill, Address addr) {
		super();
		this.fid = fid;
		this.fname = fname;
		this.skill = skill;
		this.addr = addr;
	}

	public int getFid() {
		return fid;
	}

	public void setFid(int fid) {
		this.fid = fid;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public Skill getSkill() {
		return skill;
	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}

	public Address getAddr() {
		return addr;
	}

	public void setAddr(Address addr) {
		this.addr = addr;
	}

	@Override
	public String toString() {
		return "Faculty [fid=" + fid + ", fname=" + fname + ", skill=" + skill + ", addr=" + addr + "]";
	}
	
	
}
