package com.demo.beans;

public class User {
	private int uid;
	private String email;
	private String uname;
	private String pass;
	private Address address;

	public User() {
		super();
	}

	public User(int uid, String email, String uname, String pass, Address address) {
		super();
		this.uid = uid;
		this.email = email;
		this.uname = uname;
		this.pass = pass;
		this.address = address;
	}

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "User [uid=" + uid + ", email=" + email + ", uname=" + uname + ", pass=" + pass + ", address=" + address
				+ "]";
	}

}
