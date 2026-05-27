package br.com.commandfactory.controller;

import DAO.IAnimalDAO;
import DAO.IServicoAdicionalDAO;
import decorator.ServicoAnimal;
import decorator.ServicoAnimalFactory;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Animal;
import model.ServicoAdicional;
import pagamento.PagamentoFactory;
import pagamento.RegraDePagamento;
import pagamento.Venda;

public class ConsultaServicosAnimalAction implements ICommand {

    private final IAnimalDAO animalDAO;
    private final IServicoAdicionalDAO servicoDAO;

    public ConsultaServicosAnimalAction(IAnimalDAO animalDAO, IServicoAdicionalDAO servicoDAO) {
        this.animalDAO  = animalDAO;
        this.servicoDAO = servicoDAO;
    }

    @Override
    public String executar(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            // 1. Busca o animal pelo id
            Animal animal = Animal.builder()
                .idAnimal(Integer.parseInt(req.getParameter("txtidanimal")))
                .build();
            animal = animalDAO.consultarById(animal);

            // 2. IDs dos servicos marcados como checkbox
            String[] ids = req.getParameterValues("chkServico");
            List<Integer> idsSelecionados = new ArrayList<>();
            if (ids != null) {
                for (String id : ids) idsSelecionados.add(Integer.parseInt(id));
            }

            // 3. Monta os servicos selecionados para calcular custo (Decorator)
            ServicoAnimal servicoDecorado = ServicoAnimalFactory.montar(animal, idsSelecionados, servicoDAO);

            // 4. Lista real dos servicos selecionados para passar ao pagamento
            List<ServicoAdicional> servicosSelecionados = servicoDAO.consultarTodos()
                .stream()
                .filter(s -> idsSelecionados.contains(s.getIdServico()))
                .toList();

            // 5. Pagamento via DIP (Strategy)
            String tipoPagamento = req.getParameter("tipoPagamento");
            RegraDePagamento regra = PagamentoFactory.criar(tipoPagamento);
            Venda venda = new Venda();
            venda.setRegraDePagamento(regra);
            double total = venda.calcularTotal(servicosSelecionados);

            req.setAttribute("animal",          animal);
            req.setAttribute("servicoDescricao", servicoDecorado.getDescricao());
            req.setAttribute("servicoCusto",     String.format("R$ %.2f", total));
            req.setAttribute("tipoPagamento",    regra.getNomePagamento());
            return "resultadoServicosAnimal.jsp";

        } catch (ClassNotFoundException | SQLException ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        } catch (Exception ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
