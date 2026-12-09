package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Employee;
import repository.EmployeeDAO;

@WebServlet("/EditServlet")
public class EditServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Display existing employee information
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            Employee emp = EmployeeDAO.getEmployeeById(id);

            if (emp == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Employee not found.");
                return;
            }

            request.setAttribute("employee", emp);

            request.getRequestDispatcher("editEmployee.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid employee ID.");

        } catch (SQLException | ClassNotFoundException e) {

            throw new ServletException(e);
        }
    }

    // Save updated employee information

protected void doPost(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    String idValue = request.getParameter("id");

    int id;

    try {
        id = Integer.parseInt(idValue);
    } catch (NumberFormatException e) {
        response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                "Invalid employee ID.");
        return;
    }

    Employee emp = new Employee();

    emp.setId(id);
    emp.setName(request.getParameter("name"));
    emp.setDob(request.getParameter("dob"));
    emp.setPosition(request.getParameter("position"));
    emp.setDepartment(request.getParameter("department"));

    try {

        LocalDate birthDate = LocalDate.parse(emp.getDob());

        if (birthDate.isAfter(LocalDate.now().minusYears(18))) {
            throw new IllegalArgumentException(
                    "Employee must be at least 18 years old.");
        }

        EmployeeDAO.updateEmployee(emp);

        response.sendRedirect(
                request.getContextPath() + "/listEmployee");

    } catch (IllegalArgumentException e) {

        request.setAttribute("errorMessage", e.getMessage());
        request.setAttribute("employee", emp);

        request.getRequestDispatcher("editEmployee.jsp")
                .forward(request, response);

    } catch (java.time.format.DateTimeParseException e) {

        request.setAttribute("errorMessage", "Please enter a valid date of birth.");
        request.setAttribute("employee", emp);

        request.getRequestDispatcher("editEmployee.jsp")
                .forward(request, response);

    } catch (SQLException | ClassNotFoundException e) {

        throw new ServletException(e);
    }
}
}