<%@ page import="BasicStoreWebsite.Product" %>
<%@ page import="java.util.Map" %><%--
  Created by IntelliJ IDEA.
  User: mzare
  Date: 08-Jun-25
  Time: 5:49 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    Map<String, Product> productByID = (Map<String, Product>) application.getAttribute("products by id");
    String id = (String) request.getParameter("id");
    String name = (String)productByID.get(id).name();
    String imageLink = (String)("store-images/" + (String)productByID.get(id).imagefile());
    Double price = (Double)productByID.get(id).price();


%>
<html>
<head>
    <title><%=name%></title>
</head>
<body>
    <h1><%=name%></h1>
    <img src="<%= imageLink %>" alt="<%= name %>" style="max-width:300px;"/>
    <p>$<%=price%></p>
    <form action="add-to-cart" method="post">
        <input type="hidden" name="productId" value="<%= id %>">
        <button type="submit">Add to Cart</button>
    </form>
</body>
</html>


