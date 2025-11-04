package com.main;

import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Scanner;

import com.EmployeeDAO.EmployeeDAO;
import com.employee.Employee;

public class Main {
	
	public static Scanner sc=new Scanner(System.in);
	
	public static void showMenu() {
		System.out.println("press 1 for Adding Employee In The Database:");
		System.out.println("press 2 for Update Existing Data OF Employee In The Database:");
		System.out.println("press 3 for Delete Existing data of Employee from The Database:");
		System.out.println("press 4 for find Employee By Id from The Database:");
		System.out.println("press 5 for Showing All The Employee Present In The Database:");
	}
	
	public static Employee getEmployee() throws Exception{
		System.out.println("Enter Id Of Employee");
		int id=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Name Of Employee:");
		String name=sc.nextLine();
	
		System.out.println("Enter the Department of Employee:");
		String dept=sc.nextLine();
		System.out.println("Enter the Salary Of Employee ");
		float sal=sc.nextFloat();
		LocalDateTime ltd=LocalDateTime.now();
		
		Employee emp=new Employee(id,name,dept,sal,ltd);
		return emp;
	}

	public static void main(String[] args) {
		char press=' ';
		do { 
			 showMenu();
			 System.out.println("Select The Opration Which You Wants TO Perform");
			 int option=sc.nextInt();
			 
			 switch(option) {
			 
			 case 1:try {
				 EmployeeDAO.addEmployee(getEmployee());}
			 catch(Exception e) {
				 System.out.println("Enter Valid Credentials"+" "+e.getMessage());
			 }
			 break;
			 
			 case 2:System.out.println("****Edit Only Those Fields because with Same Name or Id you Will Get Existing Data Of EMPLOYEE****");
		     try {
				 EmployeeDAO.updateEmployeeDetails(getEmployee());}
			 catch(Exception e) {
				 System.out.println("Enter Valid Credentials"+" "+e.getMessage());
			 }
			 break;
			 
			 case 3:System.out.println("Enter ID Of Employee Which You Wants To Delete");
			 int num=sc.nextInt();
			 EmployeeDAO.deleteEmployeeDetails(num);
			 break;
			 
			 case 4:System.out.println("Enter Employee Id:");
			 int number=sc.nextInt();
			 try {
				 Employee e1=EmployeeDAO.findEmployeeById(number);
			       System.out.println(e1);
				 }
			 catch(NullPointerException e) {
				 System.out.println(e.getMessage());
			 }
			 break;
			 
			 case 5:
			Iterator itr= EmployeeDAO.showAllEmployee().iterator();
			while(itr.hasNext()) {
				
			}
			 
			 break;
			 }
			 
			
			System.out.println("Do you Wants To Proceed Again If Yes then Press Y OR y");
			press=sc.next().charAt(0);
		}while(press=='y'||press=='Y');

	}

}
