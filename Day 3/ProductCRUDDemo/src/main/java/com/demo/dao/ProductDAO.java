package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;

public interface ProductDAO {

	List<Product> findAllProducts();

	boolean save(Product p);

}
