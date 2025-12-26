package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Product;
import com.mysql.cj.protocol.Resultset;

public class ProductDaoIMPL implements ProductDAO {

	static Connection conn;
	static PreparedStatement insertProd;
	static PreparedStatement deleteProd;
	static PreparedStatement findProd;
	static PreparedStatement findAllProd;
	static PreparedStatement updateProd;
	static {
		try {
			conn = DBUtil.getMyConnection();
			insertProd = conn.prepareStatement("insert into myproduct values(?,?,?,?,?)");
			deleteProd = conn.prepareStatement("delete from myproduct where pid=?");
			findProd = conn.prepareStatement("select * from myproduct where pid=?");
			findAllProd = conn.prepareStatement("select * from myproduct");
			updateProd = conn.prepareStatement("update myproduct set qty=?,price=? where pid=?");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean save(Product p) {
		try {
			insertProd.setInt(1, p.getPid());
			insertProd.setString(2, p.getPname());
			insertProd.setInt(3, p.getQty());
			insertProd.setDouble(4, p.getPrice());
			insertProd.setDate(5, java.sql.Date.valueOf(p.getLdt()));
			int n = insertProd.executeUpdate();
			return n > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean delete(int id) {
		try {
			deleteProd.setInt(1, id);
			int n = deleteProd.executeUpdate();
			if (n > 0) {
				return true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public Product find(int id) {
		Product p = null;
		try {
			findProd.setInt(1, id);
			ResultSet rs = findProd.executeQuery();
			if (rs.next()) {
				if (rs.getDate(5) != null) {
					p = new Product(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getDouble(4),
							rs.getDate(5).toLocalDate());
				}else {
					p = new Product(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),null);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return p;
	}

	@Override
	public List<Product> getAll() {
		List<Product> plist = new ArrayList<>();
		try {
			ResultSet rs = findAllProd.executeQuery();
			while(rs.next()) {
				if(rs.getDate(5) != null) {
					plist.add(new Product(rs.getInt(1),rs.getString(2), rs.getInt(3), rs.getDouble(4),
							rs.getDate(5).toLocalDate()));
				}else {
					plist.add(new Product(rs.getInt(1),rs.getString(2), rs.getInt(3), rs.getDouble(4),
							null));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return plist;
	}

	@Override
	public boolean modifyById(int id, int qty, double price) {
		try {
			updateProd.setInt(1, qty);
			updateProd.setDouble(2, price);
			updateProd.setInt(3, id);
			int n = updateProd.executeUpdate();
			if(n>0) {
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

}
