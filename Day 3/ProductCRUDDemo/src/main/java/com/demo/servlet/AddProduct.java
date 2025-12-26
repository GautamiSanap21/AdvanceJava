package com.demo.servlet;

import com.demo.beans.*;
import com.demo.service.ProductService;
import com.demo.service.ProductServiceImpl;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddProduct extends HttpServlet {
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		int pid = Integer.parseInt(request.getParameter("pid"));
		String pname = request.getParameter("pname");
		Double price = Double.parseDouble(request.getParameter("price"));
		int qty = Integer.parseInt(request.getParameter("qty"));
		String dt = request.getParameter("expdate");
//		LocalDate ldt = LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd-MM-yyyy"));
		int cid = Integer.parseInt(request.getParameter("cid"));
		Product p = new Product(pid,pname,price,qty,dt,cid);
		ProductService pservice = new ProductServiceImpl();
		boolean status = pservice.addProduct(p);
		RequestDispatcher rd = request.getRequestDispatcher("showproduct");
		rd.forward(request, response);
	}
}
