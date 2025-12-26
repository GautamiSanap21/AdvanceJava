package com.demo.service;

import java.util.List;

import com.demo.beans.Product;

public interface ProductService {

	boolean addProduct();

	boolean deleteProduct();

	Product findByID(int id);

	List<Product> displayAll();

	boolean updateById(int id, int qty, double price);

}
