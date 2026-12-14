<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Login</title>
</head>
<body>
	<h2>User Login</h2>
	<br>
	<c:if test="${not empty errorMessage}">
		<p style="color: red;">${errorMessage}</p>
	</c:if>
	<form action="${pageContext.request.contextPath}/LoginServlet" method="post">
		Email <br>
		<input type="email" name="email" required placeholder="Enter your email">
		<br><br>
		
		Password <br>
		<input type="password" name="password" required placeholder="Enter your password">
		<br><br>
		
		<input type="submit" value="Login">
	</form>
	<br>
	<p>Don't have an account? <a href="${pageContext.request.contextPath}/user/Register.jsp">Register here</a></p>
</body>
</html>
