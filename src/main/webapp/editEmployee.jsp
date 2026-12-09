<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
</head>

<body>

<h2>Edit Employee</h2>

<c:if test="${not empty errorMessage}">
<p style="color:red">${errorMessage}</p>
</c:if>

<form action="${pageContext.request.contextPath}/EditServlet"
method="post">

<input type="hidden" name="id" value="${employee.id}">

Name:
<input type="text" name="name"
value="${employee.name}" required>
<br>

DOB:
<input type="date" name="dob"
value="${employee.dob}"
max="<%= java.time.LocalDate.now().minusYears(18) %>"
required>
<br>

Position:
<input type="text" name="position"
value="${employee.position}" required>
<br>

Department:
<input type="text" name="department"
value="${employee.department}" required>
<br>

<button type="submit">Update Employee</button>

</form>

<a href="${pageContext.request.contextPath}/listEmployee">
Back to Employee List
</a>

</body>
</html>