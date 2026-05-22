package controller;

import br.com.commandfactory.controller.ActionFactory;
import br.com.commandfactory.controller.ICommand;
import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ManterAnimal")
public class ManterAnimal extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String paramAction = request.getParameter("btnop");

        // Caso especial: nao vacinados (usa o DAO diretamente via ActionFactory nao se aplica)
        if ("NaoVacinados".equals(paramAction)) {
            try {
                // Reutiliza a action de consulta e chama metodo especifico via DAO injetado
                DAO.IAnimalDAO animalDAO = new DAO.AnimalDAO();
                List<model.Animal> lista = animalDAO.consultarNaoVacinados();
                request.setAttribute("lista", lista);
                RequestDispatcher rd = request.getRequestDispatcher("naoVacinados.jsp");
                rd.forward(request, response);
            } catch (Exception ex) {
                request.setAttribute("message", ex.getMessage());
                RequestDispatcher rd = request.getRequestDispatcher("erro.jsp");
                rd.forward(request, response);
            }
            return;
        }

        try {
            ICommand commandAction = ActionFactory.criarAnimalAction(paramAction);
            String pageDispatcher = commandAction.executar(request, response);
            RequestDispatcher rd = request.getRequestDispatcher(pageDispatcher);
            rd.forward(request, response);
        } catch (Exception e) {
            request.setAttribute("message", e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("erro.jsp");
            rd.forward(request, response);
        }
    }
}
