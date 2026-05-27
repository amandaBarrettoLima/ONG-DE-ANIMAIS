package br.com.commandfactory.controller;

import DAO.IServicoAdicionalDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ServicoAdicional;

public class CadastraServicoAction implements ICommand {
    private final IServicoAdicionalDAO dao;
    public CadastraServicoAction(IServicoAdicionalDAO dao) { this.dao = dao; }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            ServicoAdicional s = ServicoAdicional.builder()
                .nomeServico(req.getParameter("txtnome"))
                .descricao(req.getParameter("txtdescricao"))
                .valor(Double.parseDouble(req.getParameter("txtvalor")))
                .build();
            dao.cadastrar(s);
            req.setAttribute("message", "Servico cadastrado com sucesso!");
            return "resultado.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
