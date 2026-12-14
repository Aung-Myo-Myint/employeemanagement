package controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;
import repository.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("Login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // Validate empty fields
            if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
                throw new IllegalArgumentException("Email and password are required.");
            }

            // Authenticate user
            User user = UserDAO.loginUser(email.trim(), password);

            if (user == null) {
                throw new IllegalArgumentException("Invalid email or password.");
            }

            // Save user in session
            HttpSession session = request.getSession();
            session.setAttribute("loggedInUser", user);

            // Redirect based on role
            String role = user.getRole();
            if ("admin".equalsIgnoreCase(role)) {
                response.sendRedirect(request.getContextPath() + "/user/admindashboard.jsp");
            } else if ("user".equalsIgnoreCase(role)) {
                response.sendRedirect(request.getContextPath() + "/user/userdashboard.jsp");
            } else {
                throw new IllegalArgumentException("Unauthorized role: " + role);
            }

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
