package br.com.commandfactory.controller;

import DAO.IAnimalServicoDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.AnimalServico;

public class ConsultaTodosAnimalServicoAction implements ICommand {

    private final IAnimalServicoDAO animalServicoDAO;

    public ConsultaTodosAnimalServicoAction(IAnimalServicoDAO animalServicoDAO) {
        this.animalServicoDAO = animalServicoDAO;
    }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            List<AnimalServico> historico = animalServicoDAO.consultarTodos();
            req.setAttribute("historico", historico);
            return "resultadoTodosServicosAnimais.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
