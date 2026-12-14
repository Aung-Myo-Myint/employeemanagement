package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.User;

public class UserDAO {

    // ADD USER (REGISTER)
    public static void addUser(User user) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO user (email, password, role) VALUES (?, ?, ?)";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        
        ps.setString(1, user.getEmail());
        ps.setString(2, user.getPassword());
        ps.setString(3, user.getRole());

        int row = ps.executeUpdate();
        if (row > 0) {
            System.out.println("User registration successful");
        } else {
            System.out.println("User registration failed");
        }

        ps.close();
        con.close();
    }

    // CHECK IF EMAIL ALREADY EXISTS
    public static boolean isEmailExists(String email) throws SQLException, ClassNotFoundException {
        String sql = "SELECT id FROM user WHERE email = ?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        
        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();

        rs.close();
        ps.close();
        con.close();
        
        return exists;
    }

    // GET ALL USERS
    public static List<User> getAllUsers() throws ClassNotFoundException, SQLException {
        List<User> users = new ArrayList<User>();
        String sql = "SELECT * FROM user";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
            users.add(user);
        }

        rs.close();
        ps.close();
        con.close();
        return users;
    }
    
    
    
    
    
    
    
    
    
    
    // VALIDATE USER LOGIN
    public static User loginUser(String email, String password) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM user WHERE email = ? AND password = ?";
        Connection con = DBConnection.myConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        User user = null;

        if (rs.next()) {
            user = new User();
            user.setId(rs.getInt("id"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setRole(rs.getString("role"));
        }

        rs.close();
        ps.close();
        con.close();
        return user;
    }

    
    
    
    
    
    
    
    
    
}
