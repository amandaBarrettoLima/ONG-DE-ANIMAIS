package br.com.commandfactory.controller;

import DAO.AbrigoDAO;
import DAO.AnimalDAO;
import DAO.IAbrigoDAO;
import DAO.IAnimalDAO;

/**
 * Fabrica centralizada de Actions (DIP + Decorator integrados).
 * Unico lugar que conhece as implementacoes concretas dos DAOs.
 */
public class ActionFactory {

    private static final IAnimalDAO animalDAO = new AnimalDAO();
    private static final IAbrigoDAO abrigoDAO = new AbrigoDAO();

    public static ICommand criarAnimalAction(String paramAction) {
        return switch (paramAction) {
            case "Cadastra"         -> new CadastraAnimalAction(animalDAO);
            case "Atualiza"         -> new AtualizaAnimalAction(animalDAO);
            case "EfetivaAtualiza"  -> new EfetivaAtualizaAnimalAction(animalDAO);
            case "Deleta"           -> new DeletaAnimalAction(animalDAO);
            case "ConsultaById"     -> new ConsultaByIdAnimalAction(animalDAO);
            case "ConsultaTodos"    -> new ConsultaTodosAnimalAction(animalDAO);
            case "ConsultaServicos" -> new ConsultaServicosAnimalAction(animalDAO); // NOVO
            default -> throw new IllegalArgumentException("Action desconhecida para Animal: " + paramAction);
        };
    }

    public static ICommand criarAbrigoAction(String paramAction) {
        return switch (paramAction) {
            case "Cadastra"        -> new CadastraAbrigoAction(abrigoDAO);
            case "Atualiza"        -> new AtualizaAbrigoAction(abrigoDAO);
            case "EfetivaAtualiza" -> new EfetivaAtualizaAbrigoAction(abrigoDAO);
            case "Deleta"          -> new DeletaAbrigoAction(abrigoDAO);
            case "ConsultaById"    -> new ConsultaByIdAbrigoAction(abrigoDAO);
            case "ConsultaTodos"   -> new ConsultaTodosAbrigoAction(abrigoDAO);
            default -> throw new IllegalArgumentException("Action desconhecida para Abrigo: " + paramAction);
        };
    }
}
