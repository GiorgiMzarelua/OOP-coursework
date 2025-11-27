<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <title>Create New Account</title>
</head>
<body>
<h1>Create New Account</h1>
<p>Please enter proposed name or password</p>
<form action="CreateAccountServlet" method="post">
  Username: <input type="text" name="username" required><br>
  Password: <input type="password" name="password" required><br>
  <input type="submit" value="log in">
</form>
</body>
</html>
