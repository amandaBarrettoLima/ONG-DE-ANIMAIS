<%@page import="model.Abrigo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Consultar Abrigo por ID</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🔍 Resultado — Consulta Abrigo por ID</h2>
        <%
            Abrigo a = (Abrigo) request.getAttribute("a");
            if (a != null && a.getNomeAbrigo() != null) {
        %>
        <div class="detalhe-box">
            <div class="detalhe-item"><label>ID</label><span><%= a.getIdAbrigo() %></span></div>
            <div class="detalhe-item"><label>Nome</label><span><%= a.getNomeAbrigo() %></span></div>
            <div class="detalhe-item"><label>Telefone</label><span><%= a.getTelefone() %></span></div>
            <% if (a.getEndereco() != null) { %>
            <div class="detalhe-item"><label>Rua</label><span><%= a.getEndereco().getRua() %></span></div>
            <div class="detalhe-item"><label>Número</label><span><%= a.getEndereco().getNumero() %></span></div>
            <div class="detalhe-item"><label>Cidade</label><span><%= a.getEndereco().getCidade() %></span></div>
            <div class="detalhe-item"><label>CEP</label><span><%= a.getEndereco().getCep() %></span></div>
            <% } %>
        </div>
        <% } else { %>
        <div class="msg-error">Abrigo não encontrado.</div>
        <% } %>
        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
