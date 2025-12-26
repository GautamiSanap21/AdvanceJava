package com.demo.SpringBootMVCCRUD.service;

import java.util.List;

import com.demo.SpringBootMVCCRUD.beans.Product;

public interface ProductService {

	List<Product> getAllProducts();

	void addnewproduct(Product product);

	Product getById(int pid);

	void updateproduct(Product prod);

	void deleteproduct(int pid);

}
