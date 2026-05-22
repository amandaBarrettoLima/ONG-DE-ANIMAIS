<%@page import="model.Animal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Servicos do Animal</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🩺 Resultado &mdash; Servicos Solicitados</h2>
        <%
            Animal animal = (Animal) request.getAttribute("animal");
            String descricao = (String) request.getAttribute("servicoDescricao");
            String custo     = (String) request.getAttribute("servicoCusto");
        %>
        <div class="detalhe-box">
            <div class="detalhe-item">
                <label>Animal</label>
                <span><%= animal != null ? animal.getNomeAnimal() : "-" %></span>
            </div>
            <div class="detalhe-item">
                <label>Servicos</label>
                <span><%= descricao != null ? descricao : "Nenhum servico selecionado" %></span>
            </div>
            <div class="detalhe-item">
                <label>Custo Total</label>
                <span><strong><%= custo != null ? custo : "R$ 0,00" %></strong></span>
            </div>
        </div>
        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">&#8592; Voltar ao Inicio</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais &mdash; Sistema de Gestao</footer>
</body>
</html>
