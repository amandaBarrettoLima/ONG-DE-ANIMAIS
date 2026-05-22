<%@page import="java.util.List"%>
<%@page import="model.Animal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Animais Não Vacinados</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="alert-box">
        <h2>⚠️ Animais Não Vacinados</h2>
        <%
            List<Animal> lista = (List<Animal>) request.getAttribute("lista");
            if (lista != null && !lista.isEmpty()) {
        %>
        <table>
            <thead>
                <tr>
                    <th>Nome do Animal</th>
                    <th>Espécie</th>
                    <th>Raça</th>
                    <th>Abrigo</th>
                </tr>
            </thead>
            <tbody>
                <% for (Animal a : lista) { %>
                <tr>
                    <td><strong><%= a.getNomeAnimal() %></strong></td>
                    <td><%= a.getEspecie() %></td>
                    <td><%= a.getRaca() %></td>
                    <td><%= a.getAbrigo() != null ? a.getAbrigo().getNomeAbrigo() : "-" %></td>
                </tr>
                <% } %>
            </tbody>
        </table>
        <p style="margin-top:12px; font-size:0.85rem; color:#888;">
            Total: <strong><%= lista.size() %></strong> animal(is) aguardando vacinação.
        </p>
        <% } else { %>
        <div class="msg-success" style="margin-top:10px;">
            ✔️ Todos os animais estão vacinados!
        </div>
        <% } %>
    </div>
    <div class="form-actions">
        <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>