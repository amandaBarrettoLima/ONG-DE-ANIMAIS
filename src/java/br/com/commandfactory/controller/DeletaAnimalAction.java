package br.com.commandfactory.controller;

import DAO.IAnimalDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Animal;

public class DeletaAnimalAction implements ICommand {

    private final IAnimalDAO animalDAO;

    public DeletaAnimalAction(IAnimalDAO animalDAO) {
        this.animalDAO = animalDAO;
    }

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pagina;
        try {
            Animal a = Animal.builder()
                    .idAnimal(Integer.parseInt(request.getParameter("txtid")))
                    .build();

            animalDAO.deletar(a);
            List<Animal> lista = animalDAO.consultarTodos();
            request.setAttribute("lista", lista);
            pagina = "resultadoConsultarTodosAnimais.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }
        return pagina;
    }
}
