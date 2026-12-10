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

/**
 * Servlet implementation class DepartmentServlet
 */
@WebServlet("/DepartmentServlet")
public class DepartmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public DepartmentServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String deptname = request.getParameter("deptname");
		String description = request.getParameter("description");

		Department dept = new Department();
		dept.setName(deptname);
		dept.setDescription(description);

		try {
			DepartmentDAO.addDepartment(dept);
			response.sendRedirect(request.getContextPath() + "/listDepartment"); // to the list after success
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("error", "Database error: " + e.getMessage()); 
			request.getRequestDispatcher("/department/addDepartment.jsp").forward(request, response); //to the add if failed
		} 

	}

}
