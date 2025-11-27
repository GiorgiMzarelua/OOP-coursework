package BasicStoreWebsite;


import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.sql.SQLException;
import java.util.List;

@WebListener
public class ContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();
        try {
            SQLDAO sqldao = new SQLDAO();
            context.setAttribute("sqldao", sqldao);
            List<Product> products = sqldao.getAllProducts();
            context.setAttribute("products List", products);
            context.setAttribute("products by id", sqldao.getAllProductsById());
        } catch (SQLException e) {
            throw new RuntimeException("Access denied", e);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        SQLDAO sqldao = (SQLDAO) sce.getServletContext().getAttribute("sqldao");
        if (sqldao != null) {
            try {
                sqldao.closeConnection();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
