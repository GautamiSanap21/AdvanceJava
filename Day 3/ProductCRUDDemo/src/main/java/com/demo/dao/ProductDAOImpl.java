package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import com.demo.beans.Product;

public class ProductDAOImpl implements ProductDAO {

	static Connection conn;
	static PreparedStatement selectProd,insertProd;
	
	static {
		conn = DBUtil.getMyConnection();
		try {
			selectProd = conn.prepareStatement("select * from myproduct");
			insertProd = conn.prepareStatement("insert into myproduct values(?,?,?,?,?,?)");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public List<Product> findAllProducts() {
		List<Product> plist = new ArrayList<>();
		try {
			ResultSet rs=selectProd.executeQuery();
			while(rs.next()) {
				plist.add(new Product(rs.getInt(1),rs.getString(2),rs.getDouble(3),rs.getInt(4),rs.getString(5),rs.getInt(6)));
			}
			return plist;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	@Override
	public boolean save(Product p) {
		try {
			insertProd.setInt(1, p.getPid());
			insertProd.setString(2, p.getPname());
			insertProd.setDouble(3, p.getPrice());
			insertProd.setInt(4, p.getQty());
			insertProd.setString(5, p.getExpDate());
			insertProd.setInt(6, p.getCid());
			int n = insertProd.executeUpdate();
			return n>0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
