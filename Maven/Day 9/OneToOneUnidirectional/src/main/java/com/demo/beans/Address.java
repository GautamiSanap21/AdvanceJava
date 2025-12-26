package com.demo.beans;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table
public class Address {
	@Id
	private int AId;
	private String City;
	private String Pincode;


	public int getAId() {
		return AId;
	}

	public void setAId(int aId) {
		AId = aId;
	}

	public String getPincode() {
		return Pincode;
	}

	public void setPincode(String pincode) {
		Pincode = pincode;
	}

	public String getCity() {
		return City;
	}

	public void setCity(String city) {
		City = city;
	}

	public Address() {
		super();
	}

	public Address(int AId,String city,String pincode) {
		super();
		this.AId = AId;
		City = city;
		Pincode = pincode;
	}

	@Override
	public String toString() {
		return "Address [AId=" + AId + ", Pincode=" + Pincode + ", City=" + City + "]";
	}
}
