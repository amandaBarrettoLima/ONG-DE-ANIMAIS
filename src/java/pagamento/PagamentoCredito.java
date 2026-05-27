package pagamento;

import java.util.List;
import model.ServicoAdicional;

// Credito: acrescenta 5% de taxa
public class PagamentoCredito implements RegraDePagamento {

    private static final double TAXA = 1.05;

    @Override
    public double pagar(List<ServicoAdicional> servicos) {
        double subtotal = servicos.stream().mapToDouble(ServicoAdicional::getValor).sum();
        return subtotal * TAXA;
    }

    @Override
    public String getNomePagamento() { return "Credito"; }
}
