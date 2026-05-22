package decorator;

/**
 * CONCRETE DECORATOR — adiciona o servico de Castracao.
 */
public class CastracaoDecorator extends ServicoDecorator {

    private static final double CUSTO_CASTRACAO = 250.00;

    public CastracaoDecorator(ServicoAnimal servicoAnimal) {
        super(servicoAnimal);
    }

    @Override
    public String getDescricao() {
        return servicoAnimal.getDescricao() + " + Castracao";
    }

    @Override
    public double getCusto() {
        return servicoAnimal.getCusto() + CUSTO_CASTRACAO;
    }
}
