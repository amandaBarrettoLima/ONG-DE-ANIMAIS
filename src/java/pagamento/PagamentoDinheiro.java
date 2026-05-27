package pagamento;

import java.util.List;
import model.ServicoAdicional;

public class PagamentoDinheiro implements RegraDePagamento {

    @Override
    public double pagar(List<ServicoAdicional> servicos) {
        return servicos.stream().mapToDouble(ServicoAdicional::getValor).sum();
    }

    @Override
    public String getNomePagamento() { return "Dinheiro"; }
}
