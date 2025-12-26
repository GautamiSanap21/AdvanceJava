package com.demo.SpringbootMVCProductCrud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.demo.SpringbootMVCProductCrud.dao.ProductDAO;
import com.demo.SpringbootMVCProductCrud.beans.Product;

public interface ProductService {

	List<Product> getAllProducts();

	void addnewproduct(Product product);

	Product getById(int pid);

	void updateproduct(Product prod);

	void deleteproduct(int pid);
	

}
