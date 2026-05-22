<%@page import="model.Animal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Consultar Animal por ID</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🔍 Resultado — Consulta Animal por ID</h2>
        <%
            Animal a = (Animal) request.getAttribute("a");
            if (a != null && a.getNomeAnimal() != null) {
        %>
        <div class="detalhe-box">
            <div class="detalhe-item"><label>ID</label><span><%= a.getIdAnimal() %></span></div>
            <div class="detalhe-item"><label>Nome</label><span><%= a.getNomeAnimal() %></span></div>
            <div class="detalhe-item"><label>Espécie</label><span><%= a.getEspecie() %></span></div>
            <div class="detalhe-item"><label>Raça</label><span><%= a.getRaca() %></span></div>
            <div class="detalhe-item"><label>Idade</label><span><%= a.getIdade() %> anos</span></div>
            <div class="detalhe-item"><label>Sexo</label><span><%= a.getSexo() %></span></div>
            <div class="detalhe-item"><label>Peso</label><span><%= a.getPeso() %> kg</span></div>
            <div class="detalhe-item"><label>Vacinado</label>
                <span>
                    <% if(a.getVacinado()){ %><span class="badge-sim">✔ Sim</span>
                    <% } else { %><span class="badge-nao">✘ Não</span><% } %>
                </span>
            </div>
            <div class="detalhe-item"><label>Data de Entrada</label><span><%= a.getDataEntrada() %></span></div>
            <div class="detalhe-item"><label>Cor</label><span><%= a.getCor() %></span></div>
            <div class="detalhe-item"><label>Abrigo</label>
                <span><%= a.getAbrigo() != null ? a.getAbrigo().getNomeAbrigo() : "-" %></span>
            </div>
        </div>
        <% } else { %>
        <div class="msg-error">Animal não encontrado.</div>
        <% } %>
        <div class="form-actions" style="margin-top:20px;">
            <a href="index.html" class="btn btn-back">⬅️ Voltar ao Início</a>
        </div>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
