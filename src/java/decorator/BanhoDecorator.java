package decorator;

/**
 * CONCRETE DECORATOR — adiciona o servico de Banho e Tosa.
 */
public class BanhoDecorator extends ServicoDecorator {

    private static final double CUSTO_BANHO = 60.00;

    public BanhoDecorator(ServicoAnimal servicoAnimal) {
        super(servicoAnimal);
    }

    @Override
    public String getDescricao() {
        return servicoAnimal.getDescricao() + " + Banho e Tosa";
    }

    @Override
    public double getCusto() {
        return servicoAnimal.getCusto() + CUSTO_BANHO;
    }
}
