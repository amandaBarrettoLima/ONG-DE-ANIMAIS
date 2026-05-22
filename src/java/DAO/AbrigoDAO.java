package DAO;

import java.sql.*;
import java.util.*;
import model.Abrigo;
import model.Endereco;
import util.Conexao;

public class AbrigoDAO implements IAbrigoDAO {

    @Override
    public void cadastrar(Abrigo a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmdEnd = con.prepareStatement(
                "INSERT INTO enderecos (rua, numero, cidade, cep) VALUES (?,?,?,?)",
                PreparedStatement.RETURN_GENERATED_KEYS);
        cmdEnd.setString(1, a.getEndereco().getRua());
        cmdEnd.setInt(2, a.getEndereco().getNumero());
        cmdEnd.setString(3, a.getEndereco().getCidade());
        cmdEnd.setString(4, a.getEndereco().getCep());
        cmdEnd.execute();
        ResultSet rs = cmdEnd.getGeneratedKeys();
        int idEndereco = 0;
        if (rs.next()) {
            idEndereco = rs.getInt(1);
        }

        PreparedStatement cmd = con.prepareStatement(
                "INSERT INTO abrigos (nome_abrigo, telefone, id_endereco) VALUES (?,?,?)");
        cmd.setString(1, a.getNomeAbrigo());
        cmd.setString(2, a.getTelefone());
        cmd.setInt(3, idEndereco);
        cmd.execute();
        con.close();
    }

    @Override
    public void deletar(Abrigo a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmdGet = con.prepareStatement("SELECT id_endereco FROM abrigos WHERE id_abrigo = ?");
        cmdGet.setInt(1, a.getIdAbrigo());
        ResultSet rs = cmdGet.executeQuery();
        int idEndereco = 0;
        if (rs.next()) {
            idEndereco = rs.getInt("id_endereco");
        }

        PreparedStatement cmd = con.prepareStatement("DELETE FROM abrigos WHERE id_abrigo = ?");
        cmd.setInt(1, a.getIdAbrigo());
        cmd.execute();

        if (idEndereco > 0) {
            PreparedStatement cmdEnd = con.prepareStatement("DELETE FROM enderecos WHERE id_endereco = ?");
            cmdEnd.setInt(1, idEndereco);
            cmdEnd.execute();
        }
        con.close();
    }

    @Override
    public void atualizar(Abrigo a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmdEnd = con.prepareStatement(
                "UPDATE enderecos SET rua=?, numero=?, cidade=?, cep=? WHERE id_endereco = "
                + "(SELECT id_endereco FROM abrigos WHERE id_abrigo=?)");
        cmdEnd.setString(1, a.getEndereco().getRua());
        cmdEnd.setInt(2, a.getEndereco().getNumero());
        cmdEnd.setString(3, a.getEndereco().getCidade());
        cmdEnd.setString(4, a.getEndereco().getCep());
        cmdEnd.setInt(5, a.getIdAbrigo());
        cmdEnd.execute();

        PreparedStatement cmd = con.prepareStatement(
                "UPDATE abrigos SET nome_abrigo=?, telefone=? WHERE id_abrigo=?");
        cmd.setString(1, a.getNomeAbrigo());
        cmd.setString(2, a.getTelefone());
        cmd.setInt(3, a.getIdAbrigo());
        cmd.execute();
        con.close();
    }

    @Override
    public Abrigo consultarById(Abrigo a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "SELECT ab.*, en.rua, en.numero, en.cidade, en.cep, en.id_endereco "
                + "FROM abrigos ab JOIN enderecos en ON ab.id_endereco = en.id_endereco "
                + "WHERE ab.id_abrigo = ?");
        cmd.setInt(1, a.getIdAbrigo());
        ResultSet rs = cmd.executeQuery();
        Abrigo abrigo = new Abrigo();
        if (rs.next()) {
            abrigo.setIdAbrigo(rs.getInt("id_abrigo"));
            abrigo.setNomeAbrigo(rs.getString("nome_abrigo"));
            abrigo.setTelefone(rs.getString("telefone"));
            Endereco end = new Endereco();
            end.setIdEndereco(rs.getInt("id_endereco"));
            end.setRua(rs.getString("rua"));
            end.setNumero(rs.getInt("numero"));
            end.setCidade(rs.getString("cidade"));
            end.setCep(rs.getString("cep"));
            abrigo.setEndereco(end);
        }
        con.close();
        return abrigo;
    }

    @Override
    public List<Abrigo> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "SELECT ab.*, en.rua, en.numero, en.cidade, en.cep, en.id_endereco "
                + "FROM abrigos ab JOIN enderecos en ON ab.id_endereco = en.id_endereco");
        ResultSet rs = cmd.executeQuery();
        List<Abrigo> lista = new ArrayList<>();
        while (rs.next()) {
            Abrigo abrigo = new Abrigo();
            abrigo.setIdAbrigo(rs.getInt("id_abrigo"));
            abrigo.setNomeAbrigo(rs.getString("nome_abrigo"));
            abrigo.setTelefone(rs.getString("telefone"));
            Endereco end = new Endereco();
            end.setIdEndereco(rs.getInt("id_endereco"));
            end.setRua(rs.getString("rua"));
            end.setNumero(rs.getInt("numero"));
            end.setCidade(rs.getString("cidade"));
            end.setCep(rs.getString("cep"));
            abrigo.setEndereco(end);
            lista.add(abrigo);
        }
        con.close();
        return lista;
    }
}
