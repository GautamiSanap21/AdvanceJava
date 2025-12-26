package com.demo.SpringbootMVCProductCrud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.SpringbootMVCProductCrud.dao.ProductDAO;
import com.demo.SpringbootMVCProductCrud.beans.Product;

@Service
public class ProductServiceImpl implements ProductService{


	@Autowired
	ProductDAO pdao;

	@Override
	public List<Product> getAllProducts() {
		return pdao.findAll();
	}

	@Override
	public void addnewproduct(Product product) {
		pdao.save(product);
		
	}

	@Override
	public Product getById(int pid) {
		Optional<Product> op = pdao.findById(pid);
		if(op.isPresent()) {
			return op.get();
		}
		return null;
	}

	@Override
	public void updateproduct(Product prod) {
		Optional<Product> op = pdao.findById(prod.getPid());
		if(op.isPresent()) {
			Product p = op.get();
			p.setPname(prod.getPname());
			p.setQty(prod.getQty());
			p.setPrice(prod.getPrice());
			p.setCid(prod.getCid());
			pdao.save(p);
		}
		
	}

	@Override
	public void deleteproduct(int pid) {
		Optional<Product> op=pdao.findById(pid);
		if(op.isPresent()) {
			Product p=op.get();
			pdao.delete(p);
		}
		
	}
}
