package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.demo.beans.MyUser;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.demo.beans.MyUser;

public class LoginDaoImpl implements LoginDao {
	static Connection conn=null;
	static PreparedStatement selectUser;
		
	static {

		try {
			conn = DBUtil.getMyConnection();
			selectUser = conn.prepareStatement("select uname,pass,role from user where uname=? and pass=?");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public MyUser checkUser(String uname, String pass) {
		try {
			selectUser.setString(1,uname);
			selectUser.setString(2, pass);
			ResultSet rs = selectUser.executeQuery();
			if(rs.next()) {
				MyUser user = new MyUser(rs.getString(1),rs.getString(2), rs.getString(3));
				return user;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

}
