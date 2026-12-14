<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
</head>
<body>

    <h2>Navigation</h2>
    <ul>
       <a href="${pageContext.request.contextPath}/listEmployee">Employee List</a>
<a href="${pageContext.request.contextPath}/listDepartment">Department List</a>
<a href="${pageContext.request.contextPath}/user/Login.jsp">Logout</a>
    </ul>

</body>
</html>
