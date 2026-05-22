package auth;

public class ResultadoAutenticacao {

    private final boolean autenticado;
    private final String paginaDestino;
    private final String recursoExterno;
    private final String mensagem;

    private ResultadoAutenticacao(boolean autenticado,
            String paginaDestino,
            String recursoExterno,
            String mensagem) {
        this.autenticado = autenticado;
        this.paginaDestino = paginaDestino;
        this.recursoExterno = recursoExterno;
        this.mensagem = mensagem;
    }

    public static ResultadoAutenticacao sucesso() {
        return new ResultadoAutenticacao(true, "index.html", null, null);
    }

    public static ResultadoAutenticacao falha(String mensagem) {
        return new ResultadoAutenticacao(false, "login.jsp", null, mensagem);
    }

    public static ResultadoAutenticacao recursoExterno(String url, String mensagem) {
        return new ResultadoAutenticacao(false, null, url, mensagem);
    }

    public boolean isAutenticado() {
        return autenticado;
    }

    public String getPaginaDestino() {
        return paginaDestino;
    }

    public String getRecursoExterno() {
        return recursoExterno;
    }

    public boolean temRecursoExterno() {
        return recursoExterno != null;
    }

    public String getMensagem() {
        return mensagem;
    }
}
