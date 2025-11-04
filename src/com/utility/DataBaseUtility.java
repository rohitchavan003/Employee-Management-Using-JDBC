package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseUtility {

	private static DataBaseUtility instance;
	
	private static final String URL="jdbc:mysql://localhost:3306/Employee1";
	private static final String USERNAME="root";
	private static final String PASSWORD="root";
	
   private DataBaseUtility() {
	   
   }
	
	public static DataBaseUtility getInstance() {
		if(instance==null)
			instance=new DataBaseUtility();
		return instance;
	}
	
	public Connection getConnection() {
		Connection con=null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(URL, USERNAME, PASSWORD);}
		catch(ClassNotFoundException | SQLException e) {
			System.out.println("Driver Not Found"+e.getMessage());
		}
		return con;
	}
}
