package decorator;

/**
 * DECORATOR abstrato — mantém referência ao ServicoAnimal que está decorando
 * e delega as chamadas para ele. As subclasses só precisam adicionar o que muda.
 */
public abstract class ServicoDecorator implements ServicoAnimal {

    protected final ServicoAnimal servicoAnimal;

    public ServicoDecorator(ServicoAnimal servicoAnimal) {
        this.servicoAnimal = servicoAnimal;
    }

    @Override
    public String getDescricao() {
        return servicoAnimal.getDescricao();
    }

    @Override
    public double getCusto() {
        return servicoAnimal.getCusto();
    }
}
