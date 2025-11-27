<%@ page import="BasicStoreWebsite.Product" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    List<Product> products;
    products = (List<Product>) application.getAttribute("products List");

%>
<html>
<head>
    <title>Student Store</title>
</head>
<body>
    <h1>Student Store</h1>
    <p>Items available</p>
    <ul>
        <%
            for(int i = 0; i < products.size(); i++){
                String p = products.get(i).name();
                String id = products.get(i).productId();
                %>
            <li><a href="product.jsp?id=<%= id %>"><%= p %></a></li>
            <%
            }
        %>
    </ul>
</body>
</html>