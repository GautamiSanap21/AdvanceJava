package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.beans.Product;
import com.demo.dao.ProductDAO;

@Service
public class ProductServiceImpl implements ProductService{
    @Autowired   
    ProductDAO pdao;

	public List<Product> getAllProducts() {
		return pdao.findAllProducts();
	}

	@Override
	public boolean addproduct(Product p) {
		return pdao.save(p);
		
	}

	@Override
	public Product getById(int pid) {
		return pdao.findById(pid);
	}

	@Override
	public boolean updateproduct(Product p) {
		// TODO Auto-generated method stub
		return pdao.modifyProduct(p);
	}

	@Override
	public boolean deleteById(int pid) {
		return pdao.removeById(pid);
	}
}
