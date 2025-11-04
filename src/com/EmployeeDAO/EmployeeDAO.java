package com.EmployeeDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.employee.Employee;
import com.utility.*;
public class EmployeeDAO {

	public static int addEmployee(Employee emp) {
		int result=0;
		String sql="insert into Employee1 values (?,?,?,?,?)";
		try (Connection con=DataBaseUtility.getInstance().getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1,emp.getId());
			ps.setString(2, emp.getName());
			ps.setString(3,emp.getDept());
			ps.setFloat(4,emp.getSalary());
			ps.setTimestamp(5, Timestamp.valueOf(emp.getDate()));
			
			result=ps.executeUpdate();
		}
			
			catch(SQLException e) {
				System.out.println(""+e.getMessage());
			}
			if(result>0) {
				System.out.println("Data Successfully added in the Database:");
				return result;
				}
				else {
					System.out.println("Data Not Added Please Check The Data you Entered:");
					return 0;
				}
		}
	
	public static int updateEmployeeDetails(Employee emp) {
		 
		int result=0;
		try(Connection con=DataBaseUtility.getInstance().getConnection();
			PreparedStatement ps=con.prepareStatement("UPDATE EMPLOYEE1 SET Emp_dept=?,Emp_Salary=?,Emp_Doj=? where emp_id=?")){
			
			ps.setString(1, emp.getDept());
			ps.setFloat(2,emp.getSalary());
			ps.setTimestamp(3, Timestamp.valueOf(emp.getDate()));
			ps.setInt(4,emp.getId());
			
			result=ps.executeUpdate();
		}catch(SQLException e) {
			System.out.println("Enter the correct SQL QUERY :"+e.getMessage());
		}if(result>0)
		{
			System.out.println("Data Successfully Updated");
			return result;
		}else {
			System.out.println("Employee Id Not Exist IN The Database:");
			return 0;
		}
	}
	
	public static List<Employee> showAllEmployee() {
		
	List<Employee>emp1=new ArrayList<Employee>();
		Employee emp=null;
		try(Connection con=DataBaseUtility.getInstance().getConnection();
				PreparedStatement ps=con.prepareStatement("Select * from Employee1")){
				ResultSet rs=ps.executeQuery();
				
				while(rs.next()) {
					Timestamp ts=rs.getTimestamp(5);
					LocalDateTime ldt=ts.toLocalDateTime();
					 emp=new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),
							rs.getFloat(4),ldt);
					emp1.add(emp);
				}
				
				}catch(SQLException e) {
					System.out.println(""+e.getMessage());
				}
		return emp1;
				
	}
	
	public static int deleteEmployeeDetails(int id) {
		int result=0;
		try(Connection con=DataBaseUtility.getInstance().getConnection();
				PreparedStatement ps=con.prepareStatement("Delete from Employee1 where Emp_id=?")){
			ps.setInt(1, id);
			
			result=ps.executeUpdate();
			}catch(SQLException e) {
			   e.printStackTrace();
		}if(result>0)
		{
			System.out.println("Data Successfully Deleted");
			return result;
		}else
			System.out.println("Data Not Deleted Because Of Employee ID Not Exist In The Database");
			return 0;
	}
	
	public static Employee findEmployeeById(int id) {
		Employee emp=null;
		try(Connection con=DataBaseUtility.getInstance().getConnection();
				PreparedStatement ps=con.prepareStatement("Select * from Employee1 where Emp_id=?")){
			ps.setInt(1,id);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Timestamp ts=rs.getTimestamp(5);
				LocalDateTime ldt=ts.toLocalDateTime(); 	
				emp=new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getFloat(4),ldt);	
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}if(emp==null) {
			throw new NullPointerException("No Data Found Related To This Employee ID:");
		}else
			return emp;
	}
	
}
	


