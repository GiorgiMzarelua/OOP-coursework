package BasicStoreWebsite;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

@WebServlet("/update-cart")
public class UpdateCartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        Map<String, Cart.ItemInfo> items = cart.getItems();

        if(items != null){
            for (String id : items.keySet()) {
                String paramName = "qty_" + id;
                String qtyStr = request.getParameter(paramName);
                try {
                    int newQty = Integer.parseInt(qtyStr);
                    if (newQty <= 0) {
                        cart.removeItem(id);
                    } else {
                        cart.updateItem(id, newQty);
                    }
                } catch (NumberFormatException e) {

                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        response.sendRedirect("cart.jsp");
    }
}



