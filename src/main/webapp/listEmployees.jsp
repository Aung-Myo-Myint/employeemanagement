<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Employee" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>
</head>
<body>
    <h2>Employee Management</h2>

    <% String message = (String) request.getAttribute("message"); %>
    <% if (message != null) { %>
        <p><strong><%= message %></strong></p>
    <% } %>

    <a href="EmployeeServlet?action=new">Add New Employee</a>
    <br><br>

    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Date of Birth</th>
                <th>Position</th>
                <th>Department</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Employee> list = (List<Employee>) request.getAttribute("employeeList");
                if (list != null && !list.isEmpty()) {
                    for (Employee emp : list) {
            %>
            <tr>
                <td><%= emp.getId() %></td>
                <td><%= emp.getName() %></td>
                <td><%= emp.getDob() %></td>
                <td><%= emp.getPosition() %></td>
                <td><%= emp.getDepartment() %></td>
                <td>
                    <a href="EmployeeServlet?action=edit&id=<%= emp.getId() %>">Edit</a>
                    &nbsp;|&nbsp;
                    <a href="EmployeeServlet?action=delete&id=<%= emp.getId() %>" 
                       onclick="return confirm('Are you sure you want to delete this employee?');">Delete</a>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="6">No employees found.</td>
            </tr>
            <% } %>
        </tbody>
    </table>
    
     
</body>
</html>
