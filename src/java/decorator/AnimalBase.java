package decorator;

import model.Animal;

/**
 * CONCRETE COMPONENT — o animal sem nenhum servico adicional.
 * Ponto de partida para empilhar os decorators.
 */
public class AnimalBase implements ServicoAnimal {

    private final Animal animal;

    public AnimalBase(Animal animal) {
        this.animal = animal;
    }

    @Override
    public String getDescricao() {
        return animal.getNomeAnimal() + " (" + animal.getEspecie() + ")";
    }

    @Override
    public double getCusto() {
        return 0.0;
    }
}
