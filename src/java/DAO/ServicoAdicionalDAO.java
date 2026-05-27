package DAO;

import java.sql.*;
import java.util.*;
import model.ServicoAdicional;
import util.Conexao;

public class ServicoAdicionalDAO implements IServicoAdicionalDAO {

    @Override
    public void cadastrar(ServicoAdicional s) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "INSERT INTO servicos_adicionais (nome_servico, descricao, valor) VALUES (?,?,?)");
        cmd.setString(1, s.getNomeServico());
        cmd.setString(2, s.getDescricao());
        cmd.setDouble(3, s.getValor());
        cmd.execute();
        con.close();
    }

    @Override
    public void deletar(ServicoAdicional s) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "DELETE FROM servicos_adicionais WHERE id_servico = ?");
        cmd.setInt(1, s.getIdServico());
        cmd.execute();
        con.close();
    }

    @Override
    public void atualizar(ServicoAdicional s) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "UPDATE servicos_adicionais SET nome_servico=?, descricao=?, valor=? WHERE id_servico=?");
        cmd.setString(1, s.getNomeServico());
        cmd.setString(2, s.getDescricao());
        cmd.setDouble(3, s.getValor());
        cmd.setInt(4, s.getIdServico());
        cmd.execute();
        con.close();
    }

    @Override
    public ServicoAdicional consultarById(ServicoAdicional s) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "SELECT * FROM servicos_adicionais WHERE id_servico = ?");
        cmd.setInt(1, s.getIdServico());
        ResultSet rs = cmd.executeQuery();
        ServicoAdicional servico = new ServicoAdicional();
        if (rs.next()) {
            servico = mapear(rs);
        }
        con.close();
        return servico;
    }

    @Override
    public List<ServicoAdicional> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "SELECT * FROM servicos_adicionais ORDER BY nome_servico");
        ResultSet rs = cmd.executeQuery();
        List<ServicoAdicional> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapear(rs));
        }
        con.close();
        return lista;
    }

    private ServicoAdicional mapear(ResultSet rs) throws SQLException {
        return ServicoAdicional.builder()
            .idServico(rs.getInt("id_servico"))
            .nomeServico(rs.getString("nome_servico"))
            .descricao(rs.getString("descricao"))
            .valor(rs.getDouble("valor"))
            .build();
    }
}
