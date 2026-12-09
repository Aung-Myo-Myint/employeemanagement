package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import model.Employee;

public class EmployeeDAO {

    
    public static void addEmployee(Employee employee) throws SQLException, ClassNotFoundException {
        try {
           
            LocalDate birthDate = LocalDate.parse(employee.getDob());
            LocalDate currentDate = LocalDate.now();
            
            
            int age = Period.between(birthDate, currentDate).getYears();

            if (age < 18) {
                System.out.println("less than 18");
                return;
            }
        } catch (DateTimeParseException e) {
            System.out.println("where date.");
            return;
        }

        String sql = "insert into employee (name,dob,position,department) values(?,?,?,?)";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, employee.getName());
        ps.setString(2, employee.getDob());
        ps.setString(3, employee.getPosition());
        ps.setString(4, employee.getDepartment());
        
        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("Insert data Successful");
        } else {
            System.out.println("Insert Failed");
        }
        
        ps.close();
        con.close();
    }

    // GET ALL EMPLOYEES
    public static List<Employee> getEmployee() throws ClassNotFoundException, SQLException {
        List<Employee> employees = new ArrayList<Employee>();
        String sql = "select * from employee";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Employee emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setDob(rs.getString("dob"));
            emp.setPosition(rs.getString("position"));
            emp.setDepartment(rs.getString("department"));
            employees.add(emp);
        }
        rs.close();
        ps.close();
        con.close();
        return employees;
    }

    // GET EMPLOYEE BY ID
    public static Employee getEmployeeById(int id) throws ClassNotFoundException, SQLException {
    	 
        String sql = "select * from employee where id=?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        Employee emp = null;
        if (rs.next()) {
            emp = new Employee();
            emp.setId(rs.getInt("id"));
            emp.setName(rs.getString("name"));
            emp.setDob(rs.getString("dob"));
            emp.setPosition(rs.getString("position"));
            emp.setDepartment(rs.getString("department"));
        }
        rs.close();
        ps.close();
        con.close();
        return emp;
    }
    
    
    
    
    

    // UPDATE EMPLOYEE
    public static void updateEmployee(Employee emp) throws ClassNotFoundException, SQLException {
        String sql = "update employee set name=?, dob=?, position=?, department=? where id=?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, emp.getName());
        ps.setString(2, emp.getDob());
        ps.setString(3, emp.getPosition());
        ps.setString(4, emp.getDepartment());
        ps.setInt(5, emp.getId());
        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("Update Successful");
        } else {
            System.out.println("Update Failed");
        }
        ps.close();
        con.close();
        
        
        
        
        
        
        
    }

    // DELETE EMPLOYEE
    public static void deleteEmployee(int id) throws ClassNotFoundException, SQLException {
        String sql = "delete from employee where id=?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("Delete Successful");
        } else {
            System.out.println("Delete Failed");
        }
        ps.close();
        con.close();
    }
}
