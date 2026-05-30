package br.com.commandfactory.controller;

import DAO.IAnimalServicoDAO;
import DAO.IServicoAdicionalDAO;
import java.io.IOException;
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
import pagamento.PagamentoFactory;
import pagamento.RegraDePagamento;
import pagamento.Venda;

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
            String[] idsServicos  = req.getParameterValues("chkServico");
            String dataStr        = req.getParameter("txtdata");
            String observacao     = req.getParameter("txtobservacao");
            String tipoPagamento  = req.getParameter("tipoPagamento");

            if (idsServicos == null || idsServicos.length == 0) {
                req.setAttribute("message", "Selecione ao menos um serviço.");
                return "erro.jsp";
            }

            Date dataRealizacao = new SimpleDateFormat("yyyy-MM-dd").parse(dataStr);

            Animal animal = new Animal();
            animal.setIdAnimal(idAnimal);

            // Busca servicos selecionados no banco
            List<ServicoAdicional> todos = servicoDAO.consultarTodos();
            List<ServicoAdicional> selecionados = new ArrayList<>();

            for (String idStr : idsServicos) {
                int idServico = Integer.parseInt(idStr);
                todos.stream()
                    .filter(s -> s.getIdServico() == idServico)
                    .findFirst()
                    .ifPresent(selecionados::add);
            }

            // Calcula valor com a regra de pagamento (Strategy / DIP)
            RegraDePagamento regra = PagamentoFactory.criar(tipoPagamento);
            Venda venda = new Venda();
            venda.setRegraDePagamento(regra);
            double totalPago = venda.calcularTotal(selecionados);

            // Divide o valor pago igualmente entre os servicos registrados
            double valorPorServico = selecionados.isEmpty() ? 0 : totalPago / selecionados.size();

            // Monta os registros com forma de pagamento e valor
            List<AnimalServico> registros = new ArrayList<>();
            for (ServicoAdicional servico : selecionados) {
                registros.add(AnimalServico.builder()
                    .animal(animal)
                    .servico(servico)
                    .dataRealizacao(dataRealizacao)
                    .observacao(observacao)
                    .formaPagamento(regra.getNomePagamento())
                    .valorPago(valorPorServico)
                    .build());
            }

            animalServicoDAO.registrar(registros);

            // Envia resultado para a JSP
            List<AnimalServico> historico = animalServicoDAO.consultarPorAnimal(idAnimal);
            req.setAttribute("historico",      historico);
            req.setAttribute("idAnimal",       idAnimal);
            req.setAttribute("totalPago",      String.format("R$ %.2f", totalPago));
            req.setAttribute("tipoPagamento",  regra.getNomePagamento());
            return "resultadoServicosDoAnimal.jsp";

        } catch (Exception ex) {
            req.setAttribute("message", "Erro: " + ex.getMessage());
            return "erro.jsp";
        }
    }
}
