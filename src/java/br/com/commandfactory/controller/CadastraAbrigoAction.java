package br.com.commandfactory.controller;

import DAO.IAbrigoDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Abrigo;
import model.Endereco;

public class CadastraAbrigoAction implements ICommand {

    private final IAbrigoDAO abrigoDAO;

    public CadastraAbrigoAction(IAbrigoDAO abrigoDAO) {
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
                    .nomeAbrigo(request.getParameter("txtnome"))
                    .telefone(request.getParameter("txttelefone"))
                    .endereco(endereco)
                    .build();

            abrigoDAO.cadastrar(a);
            request.setAttribute("message", "Abrigo cadastrado");
            pagina = "resultado.jsp";

        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }

        return pagina;
    }
}
