package br.com.commandfactory.controller;

import DAO.IAnimalServicoDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.AnimalServico;

public class ConsultaServicosDoAnimalAction implements ICommand {

    private final IAnimalServicoDAO animalServicoDAO;

    public ConsultaServicosDoAnimalAction(IAnimalServicoDAO animalServicoDAO) {
        this.animalServicoDAO = animalServicoDAO;
    }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            int idAnimal = Integer.parseInt(req.getParameter("txtidanimal"));
            List<AnimalServico> historico = animalServicoDAO.consultarPorAnimal(idAnimal);
            req.setAttribute("historico", historico);
            req.setAttribute("idAnimal", idAnimal);
            return "resultadoServicosDoAnimal.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
