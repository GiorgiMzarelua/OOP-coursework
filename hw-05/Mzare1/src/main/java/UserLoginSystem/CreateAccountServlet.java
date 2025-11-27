package UserLoginSystem;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/CreateAccountServlet")
public class CreateAccountServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        AccountManager accountManager = (AccountManager) getServletContext().getAttribute("accountManager");
        if(accountManager.createAccount(username, password)) {
            request.setAttribute("username", username);
            request.getRequestDispatcher("welcome-user.jsp").forward(request, response);
        } else {
            request.setAttribute("username", username);
            request.getRequestDispatcher("account-exists.jsp").forward(request, response);
        }
    }
}
