package com.demo.service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Product;
import com.demo.dao.ProductDAO;
import com.demo.dao.ProductDaoIMPL;

public class ProductServiceImpl implements ProductService{
	ProductDAO pdao;
	

	public ProductServiceImpl() {
		pdao = new ProductDaoIMPL();
	}


	@Override
	public boolean addProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product ID:");
		int id = sc.nextInt();
		System.out.println("Enter Product Name:");
		String name = sc.next();
		System.out.println("Enter Product Quantity:");
		int qty = sc.nextInt();
		System.out.println("Enter Product Price:");
		double price = sc.nextDouble();
		System.out.println("Enter Product MFG Date:");
		String mfgDate = sc.next();
		LocalDate ldt = LocalDate.parse(mfgDate, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		Product p = new Product(id, name, qty, price, ldt);
		return pdao.save(p);
	}


	@Override
	public boolean deleteProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Product ID: ");
		int id = sc.nextInt();
		return pdao.delete(id);
	}


	@Override
	public Product findByID(int id) {
		
		return pdao.find(id);
		
	}


	@Override
	public List<Product> displayAll() {
		return pdao.getAll();
	}


	@Override
	public boolean updateById(int id, int qty, double price) {
		return pdao.modifyById(id,qty,price);
	}

}
