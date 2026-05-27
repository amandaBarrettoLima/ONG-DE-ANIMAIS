package controller;

import br.com.commandfactory.controller.ActionFactory;
import br.com.commandfactory.controller.ICommand;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ManterServico")
public class ManterServico extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException { processRequest(req, res); }

    private void processRequest(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            String paramAction = req.getParameter("btnop");
            ICommand action = ActionFactory.criarServicoAction(paramAction);
            String pagina = action.executar(req, res);

            // Se pagina for null, a action já escreveu a resposta (ex: JSON)
            if (pagina != null) {
                RequestDispatcher rd = req.getRequestDispatcher(pagina);
                rd.forward(req, res);
            }
        } catch (Exception e) {
            req.setAttribute("message", e.getMessage());
            req.getRequestDispatcher("erro.jsp").forward(req, res);
        }
    }
}
