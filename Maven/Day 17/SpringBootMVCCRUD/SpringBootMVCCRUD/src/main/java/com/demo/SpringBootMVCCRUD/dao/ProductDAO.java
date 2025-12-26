package com.demo.SpringBootMVCCRUD.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.SpringBootMVCCRUD.beans.Product;

@Repository
public interface ProductDAO extends JpaRepository<Product, Integer> {



}
