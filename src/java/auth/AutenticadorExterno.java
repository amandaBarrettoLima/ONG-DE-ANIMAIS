package auth;

import java.sql.*;
import util.Conexao;

public class AutenticadorExterno implements IAutenticador {

    private static final String URL_RECUPERACAO =
            "https://ong-animais.com.br/recuperar-acesso";

    @Override
    public ResultadoAutenticacao autenticar(String login, String senha) {
        if (login == null || login.isBlank() || senha == null || senha.isBlank()) {
            return ResultadoAutenticacao.falha("Preencha login e senha.");
        }

        try {
            Connection con = Conexao.getConexaoMySQL();
            PreparedStatement cmd = con.prepareStatement(
                "SELECT id_usuario FROM usuarios WHERE login = ? AND senha = SHA2(?, 256)"
            );
            cmd.setString(1, login.trim());
            cmd.setString(2, senha);
            ResultSet rs = cmd.executeQuery();

            if (rs.next()) {
                con.close();
                return ResultadoAutenticacao.sucesso();
            }

            con.close();
            return ResultadoAutenticacao.recursoExterno(
                URL_RECUPERACAO,
                "Credenciais inválidas. Acesse o portal para recuperar seu acesso."
            );

        } catch (ClassNotFoundException | SQLException ex) {
            return ResultadoAutenticacao.falha("Erro de conexão: " + ex.getMessage());
        }
    }
}
