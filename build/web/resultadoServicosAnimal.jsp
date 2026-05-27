<%@page import="model.Animal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Serviços do Animal</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🩺 Resultado — Serviços e Pagamento</h2>
        <%
            Animal animal        = (Animal) request.getAttribute("animal");
            String descricao     = (String) request.getAttribute("servicoDescricao");
            String custo         = (String) request.getAttribute("servicoCusto");
            String tipoPagamento = (String) request.getAttribute("tipoPagamento");
        %>
        <div class="detalhe-box">
            <div class="detalhe-item">
                <label>Animal</label>
                <span><%= animal != null ? animal.getNomeAnimal() + " (" + animal.getEspecie() + ")" : "-" %></span>
            </div>
            <div class="detalhe-item">
                <label>Serviços Contratados</label>
                <span><%= descricao != null ? descricao : "Nenhum serviço selecionado" %></span>
            </div>
            <div class="detalhe-item">
                <label>Forma de Pagamento</label>
                <span><%= tipoPagamento != null ? tipoPagamento : "-" %></span>
            </div>
            <div class="detalhe-item">
                <label>Total a Pagar</label>
                <span><strong style="font-size:1.2rem;color:var(--verde-escuro)"><%= custo != null ? custo : "R$ 0,00" %></strong></span>
            </div>
        </div>
        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
