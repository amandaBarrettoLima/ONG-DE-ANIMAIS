package br.com.commandfactory.controller;

import DAO.IAnimalDAO;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Animal;

public class ConsultaByIdAnimalAction implements ICommand {

    private final IAnimalDAO animalDAO;

    public ConsultaByIdAnimalAction(IAnimalDAO animalDAO) {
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

            a = animalDAO.consultarById(a);
            request.setAttribute("a", a);
            pagina = "resultadoConsultaByIdAnimal.jsp";
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }
        return pagina;
    }
}
