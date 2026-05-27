<%@page import="java.util.List"%>
<%@page import="model.ServicoAdicional"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Todos os Serviços</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>🩺 Serviços Adicionais Cadastrados</h2>
        <%
            List<ServicoAdicional> lista = (List<ServicoAdicional>) request.getAttribute("lista");
        %>
        <table>
            <thead>
                <tr>
                    <th>ID</th><th>Nome</th><th>Descrição</th><th>Valor</th><th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <% for (ServicoAdicional s : lista) { %>
                <tr>
                    <td><%= s.getIdServico() %></td>
                    <td><%= s.getNomeServico() %></td>
                    <td><%= s.getDescricao() %></td>
                    <td>R$ <%= String.format("%.2f", s.getValor()) %></td>
                    <td>
                        <a href="ManterServico?btnop=Atualiza&txtid=<%= s.getIdServico() %>"
                           class="btn btn-warning" style="padding:4px 10px;font-size:0.75rem;">✏️</a>
                        <a href="ManterServico?btnop=Deleta&txtid=<%= s.getIdServico() %>"
                           onclick="return confirm('Confirmar exclusão?')"
                           class="btn btn-danger" style="padding:4px 10px;font-size:0.75rem;">🗑️</a>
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
