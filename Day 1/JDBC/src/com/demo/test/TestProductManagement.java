package com.demo.test;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Product;
import com.demo.service.ProductService;
import com.demo.service.ProductServiceImpl;
public class TestProductManagement {

	public static void main(String[] args) {
		
		ProductService pservice = new ProductServiceImpl();
		
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		do {
			
			System.out.println("1.Add New Product");
			System.out.println("2.Delete Product");
			System.out.println("3.Update Product");
			System.out.println("4.Find Product By ID");
			System.out.println("5.Display All Products");
			System.out.println("6.Exit");
			System.out.print("Enter Choice: ");
			choice = sc.nextInt();
			switch (choice) {
			case 1->{
				boolean status = pservice.addProduct();
				if(status) {
					System.out.println("Added successfully");
				}else {
					System.out.println("Not added");
				}
			}
			case 2->{
				boolean status = pservice.deleteProduct();
				if(status) {
					System.out.println("Deleted successfully");
				}else {
					System.out.println("Product not found");
				}
			}
			case 3->{
				System.out.println("Enter id");
				int id = sc.nextInt();
				System.out.println("Enter quantity");
				int qty = sc.nextInt();
				System.out.println("Enter price");
				double price = sc.nextDouble();
				boolean status = pservice.updateById(id,qty,price);
				if(status) {
					System.out.println("Updated successfully");
				}else {
					System.out.println("Product not found");
				}
			}
			case 4->{
				System.out.println("Enter Product ID: ");
				int id = sc.nextInt();
				Product p = pservice.findByID(id);
				if(p==null) {
					System.out.println("Product not found");
				}else {
					System.out.println(p);
				}
			}
			case 5->{
				List<Product> plist = pservice.displayAll();
				plist.forEach(System.out::println);
			}
			case 6->{
				System.out.println("Thank you for visiting");
				
			}
			default->
				System.out.println("Invalid Choice");
			}
		} while (choice!=5);

	}

}
