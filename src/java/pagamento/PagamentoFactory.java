package pagamento;

public class PagamentoFactory {

    private PagamentoFactory() {}

    public static RegraDePagamento criar(String tipo) {
        return switch (tipo.toLowerCase()) {
            case "pix"      -> new PagamentoPix();
            case "debito"   -> new PagamentoDebito();
            case "credito"  -> new PagamentoCredito();
            case "dinheiro" -> new PagamentoDinheiro();
            default -> throw new IllegalArgumentException("Forma de pagamento invalida: " + tipo);
        };
    }
}
