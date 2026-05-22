package decorator;

/**
 * CONCRETE DECORATOR — adiciona o servico de Vacinacao.
 */
public class VacinaDecorator extends ServicoDecorator {

    private static final double CUSTO_VACINA = 80.00;

    public VacinaDecorator(ServicoAnimal servicoAnimal) {
        super(servicoAnimal);
    }

    @Override
    public String getDescricao() {
        return servicoAnimal.getDescricao() + " + Vacinacao";
    }

    @Override
    public double getCusto() {
        return servicoAnimal.getCusto() + CUSTO_VACINA;
    }
}
