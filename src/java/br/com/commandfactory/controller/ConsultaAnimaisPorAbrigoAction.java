package br.com.commandfactory.controller;

import DAO.IAbrigoDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Abrigo;

public class ConsultaAnimaisPorAbrigoAction implements ICommand {

    private final IAbrigoDAO abrigoDAO;

    public ConsultaAnimaisPorAbrigoAction(IAbrigoDAO abrigoDAO) {
        this.abrigoDAO = abrigoDAO;
    }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            Abrigo a = Abrigo.builder()
                .idAbrigo(Integer.parseInt(req.getParameter("txtid")))
                .build();
            // Usa o metodo novo do DAO que popula a lista do model Abrigo
            a = abrigoDAO.consultarAnimaisPorAbrigo(a);
            req.setAttribute("abrigo", a);
            return "resultadoAnimaisPorAbrigo.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
