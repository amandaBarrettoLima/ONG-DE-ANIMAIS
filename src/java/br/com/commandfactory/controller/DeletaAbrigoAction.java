package br.com.commandfactory.controller;

import DAO.IAbrigoDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Abrigo;

public class DeletaAbrigoAction implements ICommand {

    private final IAbrigoDAO abrigoDAO;

    public DeletaAbrigoAction(IAbrigoDAO abrigoDAO) {
        this.abrigoDAO = abrigoDAO;
    }

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pagina;
        try {
            Abrigo a = Abrigo.builder()
                    .idAbrigo(Integer.parseInt(request.getParameter("txtid")))
                    .build();

            abrigoDAO.deletar(a);
            List<Abrigo> lista = abrigoDAO.consultarTodos();
            request.setAttribute("lista", lista);
            pagina = "resultadoConsultarTodosAbrigos.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }
        return pagina;
    }
}
