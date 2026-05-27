package br.com.commandfactory.controller;

import DAO.*;

public class ActionFactory {

    private static final IAnimalDAO           animalDAO        = new AnimalDAO();
    private static final IAbrigoDAO           abrigoDAO        = new AbrigoDAO();
    private static final IServicoAdicionalDAO servicoDAO       = new ServicoAdicionalDAO();
    private static final IAnimalServicoDAO    animalServicoDAO = new AnimalServicoDAO();

    public static ICommand criarAnimalAction(String paramAction) {
        return switch (paramAction) {
            case "Cadastra"                    -> new CadastraAnimalAction(animalDAO);
            case "Atualiza"                    -> new AtualizaAnimalAction(animalDAO);
            case "EfetivaAtualiza"             -> new EfetivaAtualizaAnimalAction(animalDAO);
            case "Deleta"                      -> new DeletaAnimalAction(animalDAO);
            case "ConsultaById"                -> new ConsultaByIdAnimalAction(animalDAO);
            case "ConsultaTodos"               -> new ConsultaTodosAnimalAction(animalDAO);
            case "RegistraServicos"            -> new RegistraServicosAnimalAction(animalServicoDAO, servicoDAO);
            case "ConsultaServicosAnimal"      -> new ConsultaServicosDoAnimalAction(animalServicoDAO);
            case "ConsultaTodosServicosAnimais"-> new ConsultaTodosAnimalServicoAction(animalServicoDAO);
            default -> throw new IllegalArgumentException("Action desconhecida para Animal: " + paramAction);
        };
    }

    public static ICommand criarAbrigoAction(String paramAction) {
        return switch (paramAction) {
            case "Cadastra"                 -> new CadastraAbrigoAction(abrigoDAO);
            case "Atualiza"                 -> new AtualizaAbrigoAction(abrigoDAO);
            case "EfetivaAtualiza"          -> new EfetivaAtualizaAbrigoAction(abrigoDAO);
            case "Deleta"                   -> new DeletaAbrigoAction(abrigoDAO);
            case "ConsultaById"             -> new ConsultaByIdAbrigoAction(abrigoDAO);
            case "ConsultaTodos"            -> new ConsultaTodosAbrigoAction(abrigoDAO);
            case "ConsultaAnimaisPorAbrigo" -> new ConsultaAnimaisPorAbrigoAction(abrigoDAO);
            default -> throw new IllegalArgumentException("Action desconhecida para Abrigo: " + paramAction);
        };
    }

    public static ICommand criarServicoAction(String paramAction) {
        return switch (paramAction) {
            case "Cadastra"          -> new CadastraServicoAction(servicoDAO);
            case "Atualiza"          -> new AtualizaServicoAction(servicoDAO);
            case "EfetivaAtualiza"   -> new EfetivaAtualizaServicoAction(servicoDAO);
            case "Deleta"            -> new DeletaServicoAction(servicoDAO);
            case "ConsultaById"      -> new ConsultaByIdServicoAction(servicoDAO);
            case "ConsultaTodos"     -> new ConsultaTodosServicoAction(servicoDAO);
            case "ConsultaTodosJSON" -> new ConsultaTodosServicoJSONAction(servicoDAO); // NOVO
            default -> throw new IllegalArgumentException("Action desconhecida para Servico: " + paramAction);
        };
    }
}
