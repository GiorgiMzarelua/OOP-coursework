<%@ page import="BasicStoreWebsite.Cart" %>
<%@ page import="BasicStoreWebsite.Cart.ItemInfo" %>
<%@ page import="java.util.Map" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    Cart c = (Cart) session.getAttribute("cart");
    if (c == null) {
        c = new Cart();
        session.setAttribute("cart", c);
    }
    Map<String, ItemInfo> items = c.getItems();
    double total = 0.0;
%>

<html>
<head>
    <title>Shopping Cart</title>
</head>
<body>
<h1>Shopping Cart</h1>

<form action="update-cart" method="post">
    <ul>
        <%
            for (Map.Entry<String, ItemInfo> entry : items.entrySet()) {
                String id = entry.getKey();
                ItemInfo info = entry.getValue();
                int qty = info.getQuantity();
                double price = info.getPrice();
                String name = info.getName();
                total += qty * price;
        %>
        <li>
            <input type="text" name="qty_<%= id %>" value="<%= qty %>" size="2" />
            <%= name %>, <%= String.format("%.2f", price) %>
        </li>
        <%
            }
        %>
    </ul>

    <p>Total: $<%= String.format("%.2f", total) %></p>
    <input type="submit" value="Update Cart" />
</form>

<br>
<a href="index.jsp">Continue Shopping</a>
</body>
</html>
