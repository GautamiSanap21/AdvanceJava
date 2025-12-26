package com.demo.beans;

import java.util.List;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Order implements BeanNameAware, BeanFactoryAware, InitializingBean, DisposableBean {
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

	public void setBeanName(String name) {
		System.out.println("in setbeanname of beannameaware");

	}

	public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
		System.out.println("in setbeanfactory of beanfactoryaware");

	}

	public void afterPropertiesSet() throws Exception {
//		plist.forEach(System.out::println);
		System.out.println("in afterPropertiesSet of InitializingBean");

	}

	public void myinit() {
		System.out.println("in custom init myinit");
	}
	
	
	public void destroy() throws Exception {
		System.out.println("in destroy of DisposableBean");			
	}
	
	public void mydestroy() {
		System.out.println("in custom destroy mydestroy");
	}
	

}
