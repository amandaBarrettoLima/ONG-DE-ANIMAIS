package DAO;

import java.sql.SQLException;
import java.util.List;
import model.ServicoAdicional;

public interface IServicoAdicionalDAO {

    void cadastrar(ServicoAdicional s) throws ClassNotFoundException, SQLException;

    void deletar(ServicoAdicional s) throws ClassNotFoundException, SQLException;

    void atualizar(ServicoAdicional s) throws ClassNotFoundException, SQLException;

    ServicoAdicional consultarById(ServicoAdicional s) throws ClassNotFoundException, SQLException;

    List<ServicoAdicional> consultarTodos() throws ClassNotFoundException, SQLException;
}
