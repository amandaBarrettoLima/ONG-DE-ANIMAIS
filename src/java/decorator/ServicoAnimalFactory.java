package decorator;

import model.Animal;

/**
 * Factory utilitaria — monta o objeto ServicoAnimal com os decorators
 * a partir dos parametros que chegam da requisicao HTTP.
 *
 * Uso tipico no servlet:
 *   ServicoAnimal servico = ServicoAnimalFactory.montar(animal, true, false, true, true);
 */
public class ServicoAnimalFactory {

    private ServicoAnimalFactory() {}

    public static ServicoAnimal montar(Animal animal,
                                       boolean vacina,
                                       boolean castracao,
                                       boolean microchip,
                                       boolean banho) {
        ServicoAnimal servico = new AnimalBase(animal);

        if (vacina)     servico = new VacinaDecorator(servico);
        if (castracao)  servico = new CastracaoDecorator(servico);
        if (microchip)  servico = new MicrochipDecorator(servico);
        if (banho)      servico = new BanhoDecorator(servico);

        return servico;
    }
}
