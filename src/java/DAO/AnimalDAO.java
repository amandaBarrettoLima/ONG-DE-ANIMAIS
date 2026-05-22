package DAO;

import java.sql.*;
import java.util.*;
import model.Abrigo;
import model.Animal;
import util.Conexao;

public class AnimalDAO implements IAnimalDAO {

    @Override
    public void cadastrar(Animal a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "INSERT INTO animais (nome_animal, especie, raca, idade, sexo, peso, vacinado, data_entrada, cor, id_abrigo) VALUES (?,?,?,?,?,?,?,?,?,?)");
        cmd.setString(1, a.getNomeAnimal());
        cmd.setString(2, a.getEspecie());
        cmd.setString(3, a.getRaca());
        cmd.setInt(4, a.getIdade());
        cmd.setString(5, a.getSexo());
        cmd.setDouble(6, a.getPeso());
        cmd.setBoolean(7, a.getVacinado());
        cmd.setDate(8, new java.sql.Date(a.getDataEntrada().getTime()));
        cmd.setString(9, a.getCor());
        cmd.setInt(10, a.getAbrigo().getIdAbrigo());
        cmd.execute();
        con.close();
    }

    @Override
    public void deletar(Animal a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement("DELETE FROM animais WHERE id_animal = ?");
        cmd.setInt(1, a.getIdAnimal());
        cmd.execute();
        con.close();
    }

    @Override
    public void atualizar(Animal a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "UPDATE animais SET nome_animal=?, especie=?, raca=?, idade=?, sexo=?, peso=?, vacinado=?, data_entrada=?, cor=?, id_abrigo=? WHERE id_animal=?");
        cmd.setString(1, a.getNomeAnimal());
        cmd.setString(2, a.getEspecie());
        cmd.setString(3, a.getRaca());
        cmd.setInt(4, a.getIdade());
        cmd.setString(5, a.getSexo());
        cmd.setDouble(6, a.getPeso());
        cmd.setBoolean(7, a.getVacinado());
        cmd.setDate(8, new java.sql.Date(a.getDataEntrada().getTime()));
        cmd.setString(9, a.getCor());
        cmd.setInt(10, a.getAbrigo().getIdAbrigo());
        cmd.setInt(11, a.getIdAnimal());
        cmd.execute();
        con.close();
    }

    @Override
    public Animal consultarById(Animal a) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "SELECT an.*, ab.nome_abrigo FROM animais an JOIN abrigos ab ON an.id_abrigo = ab.id_abrigo WHERE an.id_animal = ?");
        cmd.setInt(1, a.getIdAnimal());
        ResultSet rs = cmd.executeQuery();
        Animal animal = new Animal();
        if (rs.next()) {
            animal = mapearAnimal(rs);
        }
        con.close();
        return animal;
    }

    @Override
    public List<Animal> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "SELECT an.*, ab.nome_abrigo FROM animais an JOIN abrigos ab ON an.id_abrigo = ab.id_abrigo");
        ResultSet rs = cmd.executeQuery();
        List<Animal> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapearAnimal(rs));
        }
        con.close();
        return lista;
    }

    @Override
    public List<Animal> consultarNaoVacinados() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
                "SELECT an.*, ab.nome_abrigo FROM animais an JOIN abrigos ab ON an.id_abrigo = ab.id_abrigo WHERE an.vacinado = false ORDER BY ab.nome_abrigo, an.nome_animal");
        ResultSet rs = cmd.executeQuery();
        List<Animal> lista = new ArrayList<>();
        while (rs.next()) {
            lista.add(mapearAnimal(rs));
        }
        con.close();
        return lista;
    }

    private Animal mapearAnimal(ResultSet rs) throws SQLException {
        Animal a = new Animal();
        a.setIdAnimal(rs.getInt("id_animal"));
        a.setNomeAnimal(rs.getString("nome_animal"));
        a.setEspecie(rs.getString("especie"));
        a.setRaca(rs.getString("raca"));
        a.setIdade(rs.getInt("idade"));
        a.setSexo(rs.getString("sexo"));
        a.setPeso(rs.getDouble("peso"));
        a.setVacinado(rs.getBoolean("vacinado"));
        a.setDataEntrada(rs.getDate("data_entrada"));
        a.setCor(rs.getString("cor"));
        Abrigo ab = new Abrigo();
        ab.setIdAbrigo(rs.getInt("id_abrigo"));
        ab.setNomeAbrigo(rs.getString("nome_abrigo"));
        a.setAbrigo(ab);
        return a;
    }
}
