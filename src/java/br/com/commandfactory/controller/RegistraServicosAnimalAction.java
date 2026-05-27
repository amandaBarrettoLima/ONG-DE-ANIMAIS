package br.com.commandfactory.controller;

import DAO.IAnimalServicoDAO;
import DAO.IServicoAdicionalDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Animal;
import model.AnimalServico;
import model.ServicoAdicional;

/**
 * Recebe o id do animal + ids dos servicos selecionados,
 * busca cada servico no banco e registra a associacao.
 */
public class RegistraServicosAnimalAction implements ICommand {

    private final IAnimalServicoDAO animalServicoDAO;
    private final IServicoAdicionalDAO servicoDAO;

    public RegistraServicosAnimalAction(IAnimalServicoDAO animalServicoDAO,
                                        IServicoAdicionalDAO servicoDAO) {
        this.animalServicoDAO = animalServicoDAO;
        this.servicoDAO       = servicoDAO;
    }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            int idAnimal = Integer.parseInt(req.getParameter("txtidanimal"));
            String[] idsServicos = req.getParameterValues("chkServico");
            String dataStr = req.getParameter("txtdata");
            String observacao = req.getParameter("txtobservacao");

            if (idsServicos == null || idsServicos.length == 0) {
                req.setAttribute("message", "Selecione ao menos um serviço.");
                return "erro.jsp";
            }

            Date dataRealizacao = new SimpleDateFormat("yyyy-MM-dd").parse(dataStr);
            Animal animal = new Animal();
            animal.setIdAnimal(idAnimal);

            // Busca os servicos selecionados no banco (garante valores corretos)
            List<ServicoAdicional> todos = servicoDAO.consultarTodos();
            List<AnimalServico> registros = new ArrayList<>();

            for (String idStr : idsServicos) {
                int idServico = Integer.parseInt(idStr);
                todos.stream()
                    .filter(s -> s.getIdServico() == idServico)
                    .findFirst()
                    .ifPresent(servico -> registros.add(
                        AnimalServico.builder()
                            .animal(animal)
                            .servico(servico)
                            .dataRealizacao(dataRealizacao)
                            .observacao(observacao)
                            .build()
                    ));
            }

            animalServicoDAO.registrar(registros);

            // Retorna o historico atualizado do animal
            List<AnimalServico> historico = animalServicoDAO.consultarPorAnimal(idAnimal);
            req.setAttribute("historico", historico);
            req.setAttribute("idAnimal", idAnimal);
            return "resultadoServicosDoAnimal.jsp";

        } catch (Exception ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
