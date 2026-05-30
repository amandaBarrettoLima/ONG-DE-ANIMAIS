package DAO;

import java.sql.*;
import java.util.*;
import model.Abrigo;
import model.Animal;
import model.AnimalServico;
import model.ServicoAdicional;
import util.Conexao;

public class AnimalServicoDAO implements IAnimalServicoDAO {

    @Override
    public void registrar(List<AnimalServico> registros) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "INSERT INTO animal_servico " +
            "(id_animal, id_servico, data_realizacao, observacao, forma_pagamento, valor_pago) " +
            "VALUES (?,?,?,?,?,?)");

        for (AnimalServico as : registros) {
            cmd.setInt(1, as.getAnimal().getIdAnimal());
            cmd.setInt(2, as.getServico().getIdServico());
            cmd.setDate(3, new java.sql.Date(as.getDataRealizacao().getTime()));
            cmd.setString(4, as.getObservacao());
            cmd.setString(5, as.getFormaPagamento());
            cmd.setDouble(6, as.getValorPago());
            cmd.addBatch();
        }

        cmd.executeBatch();
        con.close();
    }

    @Override
    public void deletar(AnimalServico as) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "DELETE FROM animal_servico WHERE id_animal_servico = ?");
        cmd.setInt(1, as.getIdAnimalServico());
        cmd.execute();
        con.close();
    }

    @Override
    public List<AnimalServico> consultarPorAnimal(int idAnimal) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "SELECT ans.*, " +
            "       an.nome_animal, an.especie, an.id_abrigo, " +
            "       ab.nome_abrigo, " +
            "       sa.nome_servico, sa.descricao, sa.valor " +
            "FROM   animal_servico ans " +
            "JOIN   animais an ON ans.id_animal = an.id_animal " +
            "JOIN   abrigos ab ON an.id_abrigo  = ab.id_abrigo " +
            "JOIN   servicos_adicionais sa ON ans.id_servico = sa.id_servico " +
            "WHERE  ans.id_animal = ? " +
            "ORDER BY ans.data_realizacao DESC");
        cmd.setInt(1, idAnimal);
        ResultSet rs = cmd.executeQuery();
        List<AnimalServico> lista = new ArrayList<>();
        while (rs.next()) lista.add(mapear(rs));
        con.close();
        return lista;
    }

    @Override
    public List<AnimalServico> consultarTodos() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexaoMySQL();
        PreparedStatement cmd = con.prepareStatement(
            "SELECT ans.*, " +
            "       an.nome_animal, an.especie, an.id_abrigo, " +
            "       ab.nome_abrigo, " +
            "       sa.nome_servico, sa.descricao, sa.valor " +
            "FROM   animal_servico ans " +
            "JOIN   animais an ON ans.id_animal = an.id_animal " +
            "JOIN   abrigos ab ON an.id_abrigo  = ab.id_abrigo " +
            "JOIN   servicos_adicionais sa ON ans.id_servico = sa.id_servico " +
            "ORDER BY an.nome_animal, ans.data_realizacao DESC");
        ResultSet rs = cmd.executeQuery();
        List<AnimalServico> lista = new ArrayList<>();
        while (rs.next()) lista.add(mapear(rs));
        con.close();
        return lista;
    }

    private AnimalServico mapear(ResultSet rs) throws SQLException {
        Abrigo abrigo = new Abrigo();
        abrigo.setIdAbrigo(rs.getInt("id_abrigo"));
        abrigo.setNomeAbrigo(rs.getString("nome_abrigo"));

        Animal animal = new Animal();
        animal.setIdAnimal(rs.getInt("id_animal"));
        animal.setNomeAnimal(rs.getString("nome_animal"));
        animal.setEspecie(rs.getString("especie"));
        animal.setAbrigo(abrigo);

        ServicoAdicional servico = ServicoAdicional.builder()
            .idServico(rs.getInt("id_servico"))
            .nomeServico(rs.getString("nome_servico"))
            .descricao(rs.getString("descricao"))
            .valor(rs.getDouble("valor"))
            .build();

        return AnimalServico.builder()
            .idAnimalServico(rs.getInt("id_animal_servico"))
            .animal(animal)
            .servico(servico)
            .dataRealizacao(rs.getDate("data_realizacao"))
            .observacao(rs.getString("observacao"))
            .formaPagamento(rs.getString("forma_pagamento"))
            .valorPago(rs.getDouble("valor_pago"))
            .build();
    }
}
