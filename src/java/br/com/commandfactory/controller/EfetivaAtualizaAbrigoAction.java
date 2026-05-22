package br.com.commandfactory.controller;

import DAO.IAbrigoDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Abrigo;
import model.Endereco;

public class EfetivaAtualizaAbrigoAction implements ICommand {

    private final IAbrigoDAO abrigoDAO;

    public EfetivaAtualizaAbrigoAction(IAbrigoDAO abrigoDAO) {
        this.abrigoDAO = abrigoDAO;
    }

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pagina;
        try {
            Endereco endereco = Endereco.builder()
                    .rua(request.getParameter("txtrua"))
                    .numero(Integer.parseInt(request.getParameter("txtnumero")))
                    .cidade(request.getParameter("txtcidade"))
                    .cep(request.getParameter("txtcep"))
                    .build();

            Abrigo a = Abrigo.builder()
                    .idAbrigo(Integer.parseInt(request.getParameter("txtid")))
                    .nomeAbrigo(request.getParameter("txtnome"))
                    .telefone(request.getParameter("txttelefone"))
                    .endereco(endereco)
                    .build();

            abrigoDAO.atualizar(a);
            request.setAttribute("message", "Abrigo atualizado");
            pagina = "resultado.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }
        return pagina;
    }
}
