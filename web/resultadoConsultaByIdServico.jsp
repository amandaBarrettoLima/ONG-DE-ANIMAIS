<%@page import="model.ServicoAdicional"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Detalhe do Serviço</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🩺 Detalhe do Serviço</h2>
        <% ServicoAdicional s = (ServicoAdicional) request.getAttribute("s"); %>
        <div class="detalhe-box">
            <div class="detalhe-item"><label>ID</label><span><%= s.getIdServico() %></span></div>
            <div class="detalhe-item"><label>Nome</label><span><%= s.getNomeServico() %></span></div>
            <div class="detalhe-item"><label>Descrição</label><span><%= s.getDescricao() %></span></div>
            <div class="detalhe-item"><label>Valor</label><span>R$ <%= String.format("%.2f", s.getValor()) %></span></div>
        </div>
        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
