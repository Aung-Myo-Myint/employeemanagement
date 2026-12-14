package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.User;
import repository.UserDAO;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("Register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {
            // Validate email
            if (email == null || email.trim().isEmpty()) {
                throw new IllegalArgumentException("Email is required.");
            }

            // Validate password
            if (password == null || password.trim().isEmpty()) {
                throw new IllegalArgumentException("Password is required.");
            }

            // Validate role
            List<String> validRoles = Arrays.asList("admin", "user", "manager");
            if (role == null || !validRoles.contains(role)) {
                throw new IllegalArgumentException("Please select a valid role.");
            }

            // Check if email already exists
            if (UserDAO.isEmailExists(email.trim())) {
                throw new IllegalArgumentException("This email is already registered.");
            }

            // Create User object
            User user = new User();
            user.setEmail(email.trim());
            user.setPassword(password);
            user.setRole(role);

            // Save user
            UserDAO.addUser(user);

            // Redirect after successful registration 
            response.sendRedirect(request.getContextPath() + "/user/Login.jsp");

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            doGet(request, response);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            doGet(request, response);
        }
    }
}
