package decorator;

import model.ServicoAdicional;

/**
 * Concrete Decorator generico — wraps qualquer ServicoAdicional vindo do banco.
 * Substitui os decorators fixos (VacinaDecorator, BanhoDecorator etc.).
 */
public class ServicoDBDecorator extends ServicoDecorator {

    private final ServicoAdicional servico;

    public ServicoDBDecorator(ServicoAnimal base, ServicoAdicional servico) {
        super(base);
        this.servico = servico;
    }

    @Override
    public String getDescricao() {
        return servicoAnimal.getDescricao() + " + " + servico.getNomeServico();
    }

    @Override
    public double getCusto() {
        return servicoAnimal.getCusto() + servico.getValor();
    }
}
