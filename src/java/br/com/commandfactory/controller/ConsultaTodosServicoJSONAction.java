package br.com.commandfactory.controller;

import DAO.IServicoAdicionalDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.ServicoAdicional;

/**
 * Retorna a lista de servicos como JSON para o fetch() do modal.
 * Nao precisa de JSP — escreve direto na response.
 */
public class ConsultaTodosServicoJSONAction implements ICommand {

    private final IServicoAdicionalDAO dao;

    public ConsultaTodosServicoJSONAction(IServicoAdicionalDAO dao) {
        this.dao = dao;
    }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        try {
            List<ServicoAdicional> lista = dao.consultarTodos();

            // Monta JSON manualmente (sem dependencia externa)
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < lista.size(); i++) {
                ServicoAdicional s = lista.get(i);
                json.append("{")
                    .append("\"idServico\":").append(s.getIdServico()).append(",")
                    .append("\"nomeServico\":\"").append(escapar(s.getNomeServico())).append("\",")
                    .append("\"descricao\":\"").append(escapar(s.getDescricao())).append("\",")
                    .append("\"valor\":").append(s.getValor())
                    .append("}");
                if (i < lista.size() - 1) json.append(",");
            }
            json.append("]");

            res.getWriter().write(json.toString());

        } catch (ClassNotFoundException | SQLException ex) {
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            res.getWriter().write("{\"erro\":\"" + escapar(ex.getMessage()) + "\"}");
        }

        // Retorna null: a resposta ja foi escrita, nao precisa de forward
        return null;
    }

    private String escapar(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
