<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Department</title>
</head>
<body>
    <h2>Edit Department</h2>

    <c:if test="${not empty errorMessage}">
        <p style="color: red;"><c:out value="${errorMessage}" /></p>
    </c:if>

    <form action="${pageContext.request.contextPath}/EditDepartment" method="post">
        <input type="hidden" name="id" value="<c:out value='${department.id}' />">

        Department Name: 
        <input type="text" name="name" value="<c:out value='${department.name}' />" required>
        <br><br>

        Description: 
        <input type="text" name="description" value="<c:out value='${department.description}' />" required>
        <br><br>

        <button type="submit">Update Department</button>
    </form>

    <br>
    <a href="${pageContext.request.contextPath}/listDepartment">Back to Department List</a>
</body>
</html>
