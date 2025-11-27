<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login System - Home</title>
</head>
<body>
<h1>Welcome to Our Website</h1>
<p>Please log in.</p>

<form action="LoginServlet" method="post">
    Username: <input type="text" name="username" required><br>
    Password: <input type="password" name="password" required><br>
    <input type="submit" value="Login">
</form>

<p><a href = "create-account.jsp">Create New Account</a></p>
</body>
</html>

