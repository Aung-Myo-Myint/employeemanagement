package controller;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Department;
import repository.DepartmentDAO;

@WebServlet("/EditDepartment")
public class EditDepartment extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Display existing department information
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Department dept = DepartmentDAO.getDepartmentById(id);

            if (dept == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Department not found.");
                return;
            }

            request.setAttribute("department", dept);
            request.getRequestDispatcher("department/editDepartment.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid department ID.");
        } catch (SQLException | ClassNotFoundException e) {
            throw new ServletException(e);
        }
    }

    // Save updated department information
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idValue = request.getParameter("id");
        int id;

        try {
            id = Integer.parseInt(idValue);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid department ID.");
            return;
        }

        String name = request.getParameter("name");
        String description = request.getParameter("description");

        Department dept = new Department();
        dept.setId(id);
        dept.setName(name);
        dept.setDescription(description);

        try {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Department name cannot be empty.");
            }

            DepartmentDAO.updateDepartment(dept);
            response.sendRedirect(request.getContextPath() + "/listDepartment");

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            request.setAttribute("department", dept);
            request.getRequestDispatcher("department/editDepartment.jsp")
                   .forward(request, response);
        } catch (SQLException | ClassNotFoundException e) {
            throw new ServletException(e);
        }
    }
}
