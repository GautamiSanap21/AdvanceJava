package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestCreateStatement {

	public static void main(String[] args) {
		Connection conn = null;
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			String url = "jdbc:mysql://192.168.10.117/dac24";
			conn = DriverManager.getConnection(url,"dac24","welcome");
			if(conn != null) {
				System.out.println("Connection done");
			}else {
				System.out.println("Connection not done");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
