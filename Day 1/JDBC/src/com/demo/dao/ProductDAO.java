package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;

public interface ProductDAO {

	boolean save(Product p);

	boolean delete(int id);

	Product find(int id);

	List<Product> getAll();

	boolean modifyById(int id, int qty, double price);



}
