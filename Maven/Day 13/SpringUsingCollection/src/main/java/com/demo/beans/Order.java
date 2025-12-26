package com.demo.beans;

import java.util.List;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Order{
	private int orderId;
	private String cName;
	private List<Product> plist;

	public Order() {
		super();
	}

	public Order(int orderId, String cName, List<Product> plist) {
		super();
		this.orderId = orderId;
		this.cName = cName;
		this.plist = plist;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getcName() {
		return cName;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}

	public List<Product> getPlist() {
		return plist;
	}

	public void setPlist(List<Product> plist) {
		this.plist = plist;
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", cName=" + cName + ", plist=" + plist + "]";
	}

	
	

}
