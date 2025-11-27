<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
  String username = (String)request.getAttribute("username");
%>
<html>
<head>
  <title>Account Exists</title>
</head>
<body>
<h1>The name <%=username%> is already in use</h1>
<p>Please enter another name and password</p>
<form action="LoginServlet" method="post">
  Username: <input type="text" name="username" required><br>
  Password: <input type="password" name="password" required><br>
  <input type="submit" value="Login">
</form>
</body>
</html>
