package br.com.commandfactory.controller;

import DAO.IServicoAdicionalDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ServicoAdicional;

public class DeletaServicoAction implements ICommand {
    private final IServicoAdicionalDAO dao;
    public DeletaServicoAction(IServicoAdicionalDAO dao) { this.dao = dao; }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            ServicoAdicional s = ServicoAdicional.builder()
                .idServico(Integer.parseInt(req.getParameter("txtid")))
                .build();
            dao.deletar(s);
            List<ServicoAdicional> lista = dao.consultarTodos();
            req.setAttribute("lista", lista);
            return "resultadoConsultarTodosServicos.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
