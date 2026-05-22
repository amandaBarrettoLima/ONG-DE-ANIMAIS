<%@page import="java.util.List"%>
<%@page import="model.Animal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Todos os Animais</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🐶 Todos os Animais</h2>
        <%
            List<Animal> lista = (List<Animal>) request.getAttribute("lista");
        %>
        <table>
            <thead>
                <tr>
                    <th>ID</th><th>Nome</th><th>Espécie</th><th>Raça</th>
                    <th>Idade</th><th>Sexo</th><th>Vacinado</th><th>Abrigo</th><th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <% for (Animal a : lista) { %>
                <tr>
                    <td><%= a.getIdAnimal() %></td>
                    <td><%= a.getNomeAnimal() %></td>
                    <td><%= a.getEspecie() %></td>
                    <td><%= a.getRaca() %></td>
                    <td><%= a.getIdade() %> anos</td>
                    <td><%= a.getSexo() %></td>
                    <td>
                        <% if (a.getVacinado()) { %>
                            <span class="badge-sim">✔ Sim</span>
                        <% } else { %>
                            <span class="badge-nao">✘ Não</span>
                        <% } %>
                    </td>
                    <td><%= a.getAbrigo() != null ? a.getAbrigo().getNomeAbrigo() : "-" %></td>
                    <td>
                        <a href="ManterAnimal?btnop=Deleta&txtid=<%= a.getIdAnimal() %>"
                           onclick="return confirm('Confirmar exclusão?')"
                           class="btn btn-danger" style="padding:4px 10px; font-size:0.75rem;">🗑️</a>
                        <a href="ManterAnimal?btnop=Atualiza&txtid=<%= a.getIdAnimal() %>"
                           class="btn btn-warning" style="padding:4px 10px; font-size:0.75rem;">✏️</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
