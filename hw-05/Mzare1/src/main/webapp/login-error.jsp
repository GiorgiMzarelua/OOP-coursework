<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login Failed</title>
</head>
<body>
<h1>Please Try Again</h1>
<p>Either your user name or password is incorrect. Please try again.</p>
<%--<a href="home.jsp">Back to Login</a>--%>
<form action="LoginServlet" method="post">
    Username: <input type="text" name="username" required><br>
    Password: <input type="password" name="password" required><br>
    <input type="submit" value="Login">
</form>
<p><a href = "create-account.jsp">Create New Account</a></p>
</body>
</html>