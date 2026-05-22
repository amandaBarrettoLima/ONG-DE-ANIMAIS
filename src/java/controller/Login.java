package controller;

import auth.AutenticadorAdmin;
import auth.AutenticadorExterno;
import auth.IAutenticador;
import br.com.commandfactory.controller.ICommand;
import br.com.commandfactory.controller.LoginAction;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Login")
public class Login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        IAutenticador autenticador = new AutenticadorAdmin();
        ICommand action = new LoginAction(autenticador);

        String pagina = action.executar(request, response);

        if (pagina != null) {
            RequestDispatcher rd = request.getRequestDispatcher(pagina);
            rd.forward(request, response);
        }
    }
}
