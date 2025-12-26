package com.demo.test;
import java.util.Scanner;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeSeviceImpl;
public class EmployeeMngmtSystem {

	public static void main(String[] args) {
		EmployeeService eservice = new EmployeeSeviceImpl();
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		do {
			System.out.println("1.Add new employee\n2.Delete employee by id");
			System.out.println("3.search employee by id\n4.update sal by id");
			System.out.println("5.Exit\nEnter choice");
			choice = sc.nextInt();
			
			switch(choice) {
				case 1->{
					boolean status = eservice.addNewProduct();
					if(status) {
						System.out.println("Added successfully");
					}else {
						System.out.println("Not added");
					}
				}
				case 2->{
					
				}
				case 3->{
					
				}
				case 4->{
					
				}
				case 5->{
					System.out.println("Thank you for visiting");
				}
				default->{
					System.out.println("Invalid choice");
				}
			}
		} while (choice != 6);

	}

}
