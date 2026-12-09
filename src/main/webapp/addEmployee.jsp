<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<c:if test="${not empty error}">
<div class="alert alert-danger">
${error}
</div>
</c:if>

<form action="EmployeeServlet" method="POST">

Name: <input type="text" name="name" required> <br>
Date of Birth: <input type="date" name="dob" max="<%= java.time.LocalDate.now().minusYears(18) %>"
required> <br>
Position: <input type="text" name="position" required> <br>
Department: <input type="text" name="department"> <br>
<input type="submit" value="Add">

</form>

</body>
</html>