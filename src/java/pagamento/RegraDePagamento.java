package pagamento;

import model.Animal;
import java.util.List;
import model.ServicoAdicional;

/**
 * COMPONENT — interface do Strategy de pagamento (igual ao diagrama do professor).
 */
public interface RegraDePagamento {

    /**
     * Calcula o total a pagar e retorna o valor final.
     * @param servicos lista de servicos selecionados
     * @return valor total apos regras do pagamento
     */
    double pagar(List<ServicoAdicional> servicos);

    String getNomePagamento();
}
