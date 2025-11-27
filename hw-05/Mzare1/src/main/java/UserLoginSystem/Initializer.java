package UserLoginSystem;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class Initializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        AccountManager accountManager = new AccountManager();
        ServletContext context = sce.getServletContext();
        context.setAttribute("accountManager", accountManager);
    }

}
