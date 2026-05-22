package br.com.commandfactory.controller;

import DAO.IAbrigoDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Abrigo;

public class ConsultaByIdAbrigoAction implements ICommand {

    private final IAbrigoDAO abrigoDAO;

    public ConsultaByIdAbrigoAction(IAbrigoDAO abrigoDAO) {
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

            a = abrigoDAO.consultarById(a);
            request.setAttribute("a", a);
            pagina = "resultadoConsultarByIdAbrigo.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }
        return pagina;
    }
}
