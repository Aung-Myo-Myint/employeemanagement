<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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


<form action="${pageContext.request.contextPath}/DepartmentServlet" method="POST">


Department Name: <input type="text" name="deptname" required> <br><br>
Description: <input type="text" name="description" "
required> <br> <br>

<input type="submit" value="Add Department"> <br>


</form>


</body>
</html>