package auth;

public class AutenticadorAdmin implements IAutenticador {

    private static final String LOGIN = "admin";
    private static final String SENHA = "ong2026";

    @Override
    public ResultadoAutenticacao autenticar(String login, String senha) {
        if (LOGIN.equals(login) && SENHA.equals(senha)) {
            return ResultadoAutenticacao.sucesso();
        }
        return ResultadoAutenticacao.falha("Credenciais de administrador inválidas.");
    }
}