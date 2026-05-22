package br.com.commandfactory.controller;

import auth.IAutenticador;
import auth.ResultadoAutenticacao;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginAction implements ICommand {

    private final IAutenticador autenticador;

    public LoginAction(IAutenticador autenticador) {
        this.autenticador = autenticador;
    }

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String login = request.getParameter("txtlogin");
        String senha = request.getParameter("txtsenha");

        ResultadoAutenticacao resultado = autenticador.autenticar(login, senha);

        if (resultado.isAutenticado()) {
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", login);
            session.setMaxInactiveInterval(30 * 60);
            return resultado.getPaginaDestino();
        }

        if (resultado.temRecursoExterno()) {
            response.sendRedirect(resultado.getRecursoExterno());
            return null;
        }

        request.setAttribute("message", resultado.getMensagem());
        return "login.jsp";
    }
}
