package com.demo.beans;

public class Skill {
	private int sid;
	private String sname;
	private int experience;
	
	public Skill() {
		super();
	}

	public Skill(int sid, String sname, int experience) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.experience = experience;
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

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Skill [sid=" + sid + ", sname=" + sname + ", experience=" + experience + "]";
	}
	
	
}
