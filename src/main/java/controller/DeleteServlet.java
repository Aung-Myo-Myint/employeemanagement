

package controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import repository.DepartmentDAO;
import repository.EmployeeDAO;

@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {
    	 try {

             int id = Integer.parseInt(request.getParameter("id"));

             DepartmentDAO.deleteDepartment(id);

             response.sendRedirect(
                     request.getContextPath() + "/listDepartment");

         } catch (NumberFormatException e) {

             response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                     "Invalid department ID.");

         } catch (SQLException | ClassNotFoundException e) {

             throw new ServletException(e);
         }
     }
}