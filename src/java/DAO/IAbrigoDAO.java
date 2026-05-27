package DAO;

import java.sql.SQLException;
import java.util.List;
import model.Abrigo;
import model.Animal;

public interface IAbrigoDAO {

    void cadastrar(Abrigo a) throws ClassNotFoundException, SQLException;

    void deletar(Abrigo a) throws ClassNotFoundException, SQLException;

    void atualizar(Abrigo a) throws ClassNotFoundException, SQLException;

    Abrigo consultarById(Abrigo a) throws ClassNotFoundException, SQLException;

    List<Abrigo> consultarTodos() throws ClassNotFoundException, SQLException;

    // Novo: retorna o Abrigo com a lista de animais populada
    Abrigo consultarAnimaisPorAbrigo(Abrigo a) throws ClassNotFoundException, SQLException;
}
