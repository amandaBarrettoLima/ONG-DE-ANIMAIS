package DAO;

import java.sql.*;
import java.util.*;
import model.Abrigo;
import model.Animal;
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
        int idEndereco = rs.next() ? rs.getInt(1) : 0;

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
        PreparedStatement cmdGet = con.prepareStatement(
            "SELECT id_endereco FROM abrigos WHERE id_abrigo = ?");
        cmdGet.setInt(1, a.getIdAbrigo());
        ResultSet rs = cmdGet.executeQuery();
        int idEndereco = rs.next() ? rs.getInt("id_endereco") : 0;

        PreparedStatement cmd = con.prepareStatement(
            "DELETE FROM abrigos WHERE id_abrigo = ?");
        cmd.setInt(1, a.getIdAbrigo());
        cmd.execute();

        if (idEndereco > 0) {
            PreparedStatement cmdEnd = con.prepareStatement(
                "DELETE FROM enderecos WHERE id_endereco = ?");
            cmdEnd.setInt(1, idEndereco);
            cmdEnd.execute();
        }
        con.close();
    }

    @Override
    public void atualizar(Abrigo a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmdEnd = con.prepareStatement(
            "UPDATE enderecos SET rua=?, numero=?, cidade=?, cep=? " +
            "WHERE id_endereco = (SELECT id_endereco FROM abrigos WHERE id_abrigo=?)");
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
            "SELECT ab.*, en.rua, en.numero, en.cidade, en.cep, en.id_endereco " +
            "FROM abrigos ab JOIN enderecos en ON ab.id_endereco = en.id_endereco " +
            "WHERE ab.id_abrigo = ?");
        cmd.setInt(1, a.getIdAbrigo());
        ResultSet rs = cmd.executeQuery();
        Abrigo abrigo = new Abrigo();
        if (rs.next()) {
            abrigo = mapearAbrigo(rs);
        }
        con.close();
        return abrigo;
    }

    @Override
    public List<Abrigo> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "SELECT ab.*, en.rua, en.numero, en.cidade, en.cep, en.id_endereco " +
            "FROM abrigos ab JOIN enderecos en ON ab.id_endereco = en.id_endereco");
        ResultSet rs = cmd.executeQuery();
        List<Abrigo> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapearAbrigo(rs));
        }
        con.close();
        return lista;
    }

    @Override
    public Abrigo consultarAnimaisPorAbrigo(Abrigo a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();

        // 1. Dados do abrigo
        PreparedStatement cmdAb = con.prepareStatement(
            "SELECT ab.*, en.rua, en.numero, en.cidade, en.cep, en.id_endereco " +
            "FROM abrigos ab JOIN enderecos en ON ab.id_endereco = en.id_endereco " +
            "WHERE ab.id_abrigo = ?");
        cmdAb.setInt(1, a.getIdAbrigo());
        ResultSet rsAb = cmdAb.executeQuery();
        Abrigo abrigo = new Abrigo();
        if (rsAb.next()) {
            abrigo = mapearAbrigo(rsAb);
        }

        // 2. Animais do abrigo — usa addAnimal() da lista do model
        PreparedStatement cmdAn = con.prepareStatement(
            "SELECT * FROM animais WHERE id_abrigo = ? ORDER BY nome_animal");
        cmdAn.setInt(1, a.getIdAbrigo());
        ResultSet rsAn = cmdAn.executeQuery();
        while (rsAn.next()) {
            Animal animal = new Animal();
            animal.setIdAnimal(rsAn.getInt("id_animal"));
            animal.setNomeAnimal(rsAn.getString("nome_animal"));
            animal.setEspecie(rsAn.getString("especie"));
            animal.setRaca(rsAn.getString("raca"));
            animal.setIdade(rsAn.getInt("idade"));
            animal.setSexo(rsAn.getString("sexo"));
            animal.setPeso(rsAn.getDouble("peso"));
            animal.setVacinado(rsAn.getBoolean("vacinado"));
            animal.setDataEntrada(rsAn.getDate("data_entrada"));
            animal.setCor(rsAn.getString("cor"));
            abrigo.addAnimal(animal);   // usa o metodo da lista do model Abrigo
        }

        con.close();
        return abrigo;
    }

    private Abrigo mapearAbrigo(ResultSet rs) throws SQLException {
        Abrigo ab = new Abrigo();
        ab.setIdAbrigo(rs.getInt("id_abrigo"));
        ab.setNomeAbrigo(rs.getString("nome_abrigo"));
        ab.setTelefone(rs.getString("telefone"));
        Endereco end = new Endereco();
        end.setIdEndereco(rs.getInt("id_endereco"));
        end.setRua(rs.getString("rua"));
        end.setNumero(rs.getInt("numero"));
        end.setCidade(rs.getString("cidade"));
        end.setCep(rs.getString("cep"));
        ab.setEndereco(end);
        return ab;
    }
}
