<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Registration</title>
</head>
<body>
	<h2>User Registration</h2>
	<br>
	
	<form action="RegisterServlet" method="post">
		Email <br>
		<input type="email" name="email" required placeholder="Enter your email">
		<br><br>
		
		Password <br>
		<input type="password" name="password" required placeholder="Enter your password">
		<br><br>
		
		Role <br>
		<select name="role" required>
			<option value="" disabled selected>-- Select Role --</option>
			<option value="admin">Admin</option>
			<option value="user">User</option>
			<option value="manager">Manager</option>
		</select>
		<br><br>
		
		<input type="submit" value="Register">
	</form>
</body>
</html>
