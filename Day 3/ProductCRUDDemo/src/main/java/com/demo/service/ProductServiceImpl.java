package com.demo.service;

import java.util.List;

import com.demo.beans.Product;
import com.demo.dao.ProductDAO;
import com.demo.dao.ProductDAOImpl;

public class ProductServiceImpl implements ProductService {
	
	private ProductDAO pdao;
	
	public ProductServiceImpl() {
		pdao = new ProductDAOImpl();
	}

	@Override
	public List<Product> getAllProducts() {
		
		return pdao.findAllProducts();
	}

	@Override
	public boolean addProduct(Product p) {
		return pdao.save(p);
	}

}
