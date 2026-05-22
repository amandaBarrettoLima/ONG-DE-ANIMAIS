package DAO;

import java.sql.SQLException;
import java.util.List;
import model.Animal;

public interface IAnimalDAO {

    void cadastrar(Animal a) throws ClassNotFoundException, SQLException;

    void deletar(Animal a) throws ClassNotFoundException, SQLException;

    void atualizar(Animal a) throws ClassNotFoundException, SQLException;

    Animal consultarById(Animal a) throws ClassNotFoundException, SQLException;

    List<Animal> consultarTodos() throws ClassNotFoundException, SQLException;

    List<Animal> consultarNaoVacinados() throws ClassNotFoundException, SQLException;
}
