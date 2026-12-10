<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Department List</title>
</head>
<body>
    <h2>Department List</h2>
    <p><a href="${pageContext.request.contextPath}/department/addDepartment.jsp">+ Add New Department</a></p>
    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>Department Name</th>
                <th>Description</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="dept" items="${departments}">
                <tr>
                    <td>${dept.id}</td>
                    <td>${dept.name}</td>
                    <td>${dept.description}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/editDepartment?id=${dept.id}">Edit</a> |
                        <a href="${pageContext.request.contextPath}/DeleteDeptServlet?id=${dept.id}" onclick="return confirm('Are you sure you want to delete this department?');">
                            Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty departments}">
                <tr>
                    <td colspan="4">No departments found. Click "+ Add New Department" to create one.</td>
                </tr>
            </c:if>
        </tbody>
    </table>
</body>
</html>
