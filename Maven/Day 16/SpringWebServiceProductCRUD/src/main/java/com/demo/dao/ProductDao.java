package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;

public interface ProductDao {

	List<Product> findAllProducts();

	boolean save(Product prod);

	Product findById(int pid);

	boolean modifyProduct(Product prod);

	boolean removeById(int pid);

}
