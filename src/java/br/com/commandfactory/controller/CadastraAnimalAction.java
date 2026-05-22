package br.com.commandfactory.controller;

import DAO.IAnimalDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Abrigo;
import model.Animal;

public class CadastraAnimalAction implements ICommand {

    private final IAnimalDAO animalDAO;

    public CadastraAnimalAction(IAnimalDAO animalDAO) {
        this.animalDAO = animalDAO;
    }

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String pagina;
        try {
            Date dataEntrada = new SimpleDateFormat("yyyy-MM-dd")
                    .parse(request.getParameter("txtdataentrada"));

            Abrigo abrigo = Abrigo.builder()
                    .idAbrigo(Integer.parseInt(request.getParameter("txtidabrigo")))
                    .build();

            Animal a = Animal.builder()
                    .nomeAnimal(request.getParameter("txtnome"))
                    .especie(request.getParameter("txtespecie"))
                    .raca(request.getParameter("txtraca"))
                    .idade(Integer.parseInt(request.getParameter("txtidade")))
                    .sexo(request.getParameter("txtsexo"))
                    .peso(Double.parseDouble(request.getParameter("txtpeso")))
                    .vacinado(request.getParameter("txtvacinado").equals("1"))
                    .dataEntrada(dataEntrada)
                    .cor(request.getParameter("txtcor"))
                    .abrigo(abrigo)
                    .build();

            animalDAO.cadastrar(a);
            request.setAttribute("message", "Animal cadastrado");
            pagina = "resultado.jsp";

        } catch (ClassNotFoundException | SQLException | ParseException ex) {
            request.setAttribute("message", "Erro: " + ex.getMessage());
            pagina = "erro.jsp";
        }

        return pagina;
    }
}
