<%@page import="java.util.List"%>
<%@page import="model.Abrigo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Todos os Abrigos</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🏠 Todos os Abrigos</h2>
        <%
            List<Abrigo> lista = (List<Abrigo>) request.getAttribute("lista");
        %>
        <table>
            <thead>
                <tr>
                    <th>ID</th><th>Nome</th><th>Telefone</th>
                    <th>Rua</th><th>Número</th><th>Cidade</th><th>CEP</th><th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <% for (Abrigo a : lista) { %>
                <tr>
                    <td><%= a.getIdAbrigo() %></td>
                    <td><%= a.getNomeAbrigo() %></td>
                    <td><%= a.getTelefone() %></td>
                    <td><%= a.getEndereco() != null ? a.getEndereco().getRua()    : "-" %></td>
                    <td><%= a.getEndereco() != null ? a.getEndereco().getNumero() : "-" %></td>
                    <td><%= a.getEndereco() != null ? a.getEndereco().getCidade() : "-" %></td>
                    <td><%= a.getEndereco() != null ? a.getEndereco().getCep()    : "-" %></td>
                    <td>
                        <a href="ManterAbrigo?btnop=Deleta&txtid=<%= a.getIdAbrigo() %>"
                           onclick="return confirm('Confirmar exclusão?')"
                           class="btn btn-danger" style="padding:4px 10px; font-size:0.75rem;">🗑️</a>
                        <a href="ManterAbrigo?btnop=Atualiza&txtid=<%= a.getIdAbrigo() %>"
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