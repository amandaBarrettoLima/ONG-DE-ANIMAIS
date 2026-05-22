package decorator;

/**
 * COMPONENT — interface comum para o animal base e todos os decorators.
 * Define o contrato: qualquer "versao" de servico deve saber sua descricao e custo.
 */
public interface ServicoAnimal {

    String getDescricao();

    double getCusto();
}
