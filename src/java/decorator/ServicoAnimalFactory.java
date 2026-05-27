package decorator;

import DAO.IServicoAdicionalDAO;
import model.Animal;
import model.ServicoAdicional;
import java.util.List;

/**
 * Factory atualizada: monta os decorators a partir dos IDs selecionados,
 * buscando os servicos (e seus valores) no banco via IServicoAdicionalDAO.
 */
public class ServicoAnimalFactory {

    private ServicoAnimalFactory() {}

    public static ServicoAnimal montar(Animal animal,
                                       List<Integer> idsSelecionados,
                                       IServicoAdicionalDAO servicoDAO)
            throws Exception {

        ServicoAnimal resultado = new AnimalBase(animal);

        List<model.ServicoAdicional> todos = servicoDAO.consultarTodos();
        for (model.ServicoAdicional s : todos) {
            if (idsSelecionados.contains(s.getIdServico())) {
                resultado = new ServicoDBDecorator(resultado, s);
            }
        }
        return resultado;
    }
}
