package auth;

public interface IAutenticador {
    ResultadoAutenticacao autenticar(String login, String senha);
}
