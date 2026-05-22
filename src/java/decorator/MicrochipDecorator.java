package decorator;

/**
 * CONCRETE DECORATOR — adiciona o servico de Implante de Microchip.
 */
public class MicrochipDecorator extends ServicoDecorator {

    private static final double CUSTO_MICROCHIP = 120.00;

    public MicrochipDecorator(ServicoAnimal servicoAnimal) {
        super(servicoAnimal);
    }

    @Override
    public String getDescricao() {
        return servicoAnimal.getDescricao() + " + Microchip";
    }

    @Override
    public double getCusto() {
        return servicoAnimal.getCusto() + CUSTO_MICROCHIP;
    }
}
