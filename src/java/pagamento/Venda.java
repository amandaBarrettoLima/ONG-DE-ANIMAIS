package pagamento;

import java.util.List;
import model.ServicoAdicional;

/**
 * Classe Venda — igual ao diagrama do professor.
 * Possui uma RegraDePagamento (injetada via DIP).
 */
public class Venda {

    private double           totalVendido;
    private RegraDePagamento pagamento;

    public void setRegraDePagamento(RegraDePagamento pagamento) {
        this.pagamento = pagamento;
    }

    public double calcularTotal(List<ServicoAdicional> servicos) {
        this.totalVendido = pagamento.pagar(servicos);
        return this.totalVendido;
    }

    public double getTotalVendido() { return totalVendido; }
}
