<%@page import="model.Abrigo"%>
<%@page import="model.Animal"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Animais do Abrigo</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <%
            Abrigo abrigo = (Abrigo) request.getAttribute("abrigo");
            List<Animal> animais = abrigo.listarAnimal();
        %>
        <h2>🏠 Animais do Abrigo: <%= abrigo.getNomeAbrigo() %></h2>
        <p style="color:var(--texto-suave);font-size:0.85rem;margin-bottom:14px;">
            <%= abrigo.getEndereco().getCidade() %> — Tel: <%= abrigo.getTelefone() %>
        </p>

        <% if (animais == null || animais.isEmpty()) { %>
            <p style="color:var(--texto-suave);margin-top:12px;">Nenhum animal cadastrado neste abrigo.</p>
        <% } else { %>
        <table>
            <thead>
                <tr>
                    <th>ID</th><th>Nome</th><th>Espécie</th><th>Raça</th>
                    <th>Idade</th><th>Sexo</th><th>Vacinado</th>
                </tr>
            </thead>
            <tbody>
                <% for (Animal a : animais) { %>
                <tr>
                    <td><%= a.getIdAnimal() %></td>
                    <td><%= a.getNomeAnimal() %></td>
                    <td><%= a.getEspecie() %></td>
                    <td><%= a.getRaca() %></td>
                    <td><%= a.getIdade() %> anos</td>
                    <td><%= a.getSexo() %></td>
                    <td><%= a.getVacinado() ? "✅ Sim" : "❌ Não" %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <% } %>

        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
