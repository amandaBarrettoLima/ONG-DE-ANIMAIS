package DAO;

import java.sql.SQLException;
import java.util.List;
import model.AnimalServico;

public interface IAnimalServicoDAO {

    // Registra varios servicos de uma vez para um animal
    void registrar(List<AnimalServico> registros) throws ClassNotFoundException, SQLException;

    // Deleta um registro especifico
    void deletar(AnimalServico as) throws ClassNotFoundException, SQLException;

    // Consulta todos os servicos de um animal pelo id do animal
    List<AnimalServico> consultarPorAnimal(int idAnimal) throws ClassNotFoundException, SQLException;

    // Consulta todos os registros (historico geral)
    List<AnimalServico> consultarTodos() throws ClassNotFoundException, SQLException;
}
