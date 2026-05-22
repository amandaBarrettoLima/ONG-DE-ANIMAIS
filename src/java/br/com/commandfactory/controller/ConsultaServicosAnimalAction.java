package br.com.commandfactory.controller;

import DAO.IAnimalDAO;
import decorator.ServicoAnimal;
import decorator.ServicoAnimalFactory;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Animal;

/**
 * Action que monta os servicos do animal usando o Decorator
 * e envia descricao + custo total para a view.
 */
public class ConsultaServicosAnimalAction implements ICommand {

    private final IAnimalDAO animalDAO;

    public ConsultaServicosAnimalAction(IAnimalDAO animalDAO) {
        this.animalDAO = animalDAO;
    }

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pagina;
        try {
            Animal animal = Animal.builder()
                    .idAnimal(Integer.parseInt(request.getParameter("txtid")))
                    .build();
            animal = animalDAO.consultarById(animal);

            boolean vacina    = "on".equals(request.getParameter("chkVacina"));
            boolean castracao = "on".equals(request.getParameter("chkCastracao"));
            boolean microchip = "on".equals(request.getParameter("chkMicrochip"));
            boolean banho     = "on".equals(request.getParameter("chkBanho"));

            ServicoAnimal servico = ServicoAnimalFactory.montar(animal, vacina, castracao, microchip, banho);

            request.setAttribute("servicoDescricao", servico.getDescricao());
            request.setAttribute("servicoCusto", String.format("R$ %.2f", servico.getCusto()));
            request.setAttribute("animal", animal);

            pagina = "resultadoServicosAnimal.jsp";

        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }

        return pagina;
    }
}
