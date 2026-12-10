package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.Department;

public class DepartmentDAO {

	
	
	public static void addDepartment(Department dept) throws SQLException { //take dept class
		String sql ="INSERT INTO department (name, description) VALUES (?,?)";
		Connection conn = DBConnection.myConnection();
		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1, dept.getName()); //dept name
		ps.setString(2, dept.getDescription()); //dept desc
		
		
		int row = ps.executeUpdate(); //exec
		if (row>0) {
			System.out.println("Department added successfully");
		} else {
			System.out.println("Failed");
		}
		
		ps.close();
		conn.close();
	}
	
	
	
	
	
	
	
	
	
	
	
} //End of department DAO
