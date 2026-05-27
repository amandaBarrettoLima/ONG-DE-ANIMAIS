package br.com.commandfactory.controller;

import DAO.IServicoAdicionalDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ServicoAdicional;

public class EfetivaAtualizaServicoAction implements ICommand {
    private final IServicoAdicionalDAO dao;
    public EfetivaAtualizaServicoAction(IServicoAdicionalDAO dao) { this.dao = dao; }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            ServicoAdicional s = ServicoAdicional.builder()
                .idServico(Integer.parseInt(req.getParameter("txtid")))
                .nomeServico(req.getParameter("txtnome"))
                .descricao(req.getParameter("txtdescricao"))
                .valor(Double.parseDouble(req.getParameter("txtvalor")))
                .build();
            dao.atualizar(s);
            req.setAttribute("message", "Servico atualizado com sucesso!");
            return "resultado.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
