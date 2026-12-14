//package controller;
//
//import java.io.IOException;
//import java.sql.SQLException;
//import java.util.List;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//import model.Department;
//import model.Employee;
//import repository.DepartmentDAO;
//import repository.EmployeeDAO;
//
//@WebServlet("/EmployeeServlet")
//public class EmployeeServlet extends HttpServlet {
//
//    private static final long serialVersionUID = 1L;
//
//    protected void doGet(HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        response.getWriter().append("Served at: ")
//                .append(request.getContextPath());
//    }
//
//    protected void doPost(HttpServletRequest request,
//            HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String name = request.getParameter("name");
//        String dob = request.getParameter("dob");
//        String position = request.getParameter("position");
//        String departmentIdValue = request.getParameter("departmentId");
//
//        try {
//
//            // Validate department ID
//            if (departmentIdValue == null ||
//                    departmentIdValue.trim().isEmpty()) {
//                throw new IllegalArgumentException(
//                        "Please select a department.");
//            }
//
//            int departmentId = Integer.parseInt(departmentIdValue);
//
//            // Validate date of birth
//            if (dob == null || dob.trim().isEmpty()) {
//                throw new IllegalArgumentException(
//                        "Date of birth is required.");
//            }
//
//            java.time.LocalDate birthDate =
//                    java.time.LocalDate.parse(dob);
//
//            if (birthDate.isAfter(
//                    java.time.LocalDate.now().minusYears(18))) {
//
//                throw new IllegalArgumentException(
//                        "Employee must be at least 18 years old!");
//            }
//
//         // Check whether department exists
//            List<Department> departments =
//                    DepartmentDAO.getAllDepartments();
//
//            boolean departmentExists = false;
//            String departmentName = null;
//
//            for (Department department : departments) {
//
//                if (department.getId() == departmentId) {
//
//                    departmentExists = true;
//                    departmentName = department.getName();
//
//                    break;
//                }
//            }
//
//            if (!departmentExists) {
//                throw new IllegalArgumentException(
//                        "Selected department does not exist.");
//            }
//
//            // Create Employee object
//            Employee emp = new Employee();
//
//            emp.setName(name);
//            emp.setDob(dob);
//            emp.setPosition(position);
//            emp.setDepartmentId(departmentId);
//            emp.setDepartment(departmentName);
//
//            // Save employee
//            EmployeeDAO.addEmployee(emp);
//
//            // Redirect to employee list
//            response.sendRedirect(
//                    request.getContextPath() + "/listEmployee");
//
//        } catch (IllegalArgumentException e) {
//
//            request.setAttribute("errorMessage", e.getMessage());
//
//            request.getRequestDispatcher(
//                    "addEmployee.jsp").forward(request, response);
//
//        } catch (java.time.format.DateTimeParseException e) {
//
//            request.setAttribute("errorMessage",
//                    "Please enter a valid date of birth.");
//
//            request.getRequestDispatcher(
//                    "addEmployee.jsp").forward(request, response);
//
//        } catch (SQLException | ClassNotFoundException e) {
//
//            e.printStackTrace();
//
//            request.setAttribute("errorMessage",
//                    "Database error: " + e.getMessage());
//            request.getRequestDispatcher(
//                    "addEmployee.jsp").forward(request, response);
//        }
//    }
//}



package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Department;
import model.Employee;
import repository.DepartmentDAO;
import repository.EmployeeDAO;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Department> departments = DepartmentDAO.getAllDepartments();
            request.setAttribute("departments", departments);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Could not load departments: " + e.getMessage());
        }
        request.getRequestDispatcher("addEmployee.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String dob = request.getParameter("dob");
        String position = request.getParameter("position");
        String departmentIdValue = request.getParameter("departmentId");

        try {
            // Validate department ID
            if (departmentIdValue == null || departmentIdValue.trim().isEmpty()) {
                throw new IllegalArgumentException("Please select a department.");
            }
            int departmentId = Integer.parseInt(departmentIdValue);

            // Validate date of birth
            if (dob == null || dob.trim().isEmpty()) {
                throw new IllegalArgumentException("Date of birth is required.");
            }
            java.time.LocalDate birthDate = java.time.LocalDate.parse(dob);
            if (birthDate.isAfter(java.time.LocalDate.now().minusYears(18))) {
                throw new IllegalArgumentException("Employee must be at least 18 years old!");
            }

            // Check whether department exists
            List<Department> departments = DepartmentDAO.getAllDepartments();
            boolean departmentExists = false;
            String departmentName = null;
            for (Department department : departments) {
                if (department.getId() == departmentId) {
                    departmentExists = true;
                    departmentName = department.getName();
                    break;
                }
            }
            if (!departmentExists) {
                throw new IllegalArgumentException("Selected department does not exist.");
            }

            // Create Employee object
            Employee emp = new Employee();
            emp.setName(name);
            emp.setDob(dob);
            emp.setPosition(position);
            emp.setDepartmentId(departmentId);
            emp.setDepartment(departmentName);

            // Save employee
            EmployeeDAO.addEmployee(emp);

            // Redirect to employee list
            response.sendRedirect(request.getContextPath() + "/listEmployee");

        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", e.getMessage());
            doGet(request, response);
        } catch (java.time.format.DateTimeParseException e) {
            request.setAttribute("errorMessage", "Please enter a valid date of birth.");
            doGet(request, response);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            doGet(request, response);
        }
    }
}

