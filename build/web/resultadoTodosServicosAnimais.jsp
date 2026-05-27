<%@page import="model.AnimalServico"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Histórico de Serviços</title>
    <link rel="stylesheet" href="css/estilo.css">
    <style>
        .badge-abrigo {
            display: inline-block;
            background: var(--verde-palido, #eaf3de);
            color: var(--verde-escuro, #27500a);
            border-radius: 12px;
            padding: 2px 10px;
            font-size: 0.78rem;
            font-weight: 600;
        }
    </style>
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>📋 Histórico Geral — Serviços por Animal</h2>
        <%
            List<AnimalServico> historico = (List<AnimalServico>) request.getAttribute("historico");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            double totalGeral = 0;
        %>

        <% if (historico == null || historico.isEmpty()) { %>
            <p style="color:var(--texto-suave);margin-top:12px;">Nenhum serviço registrado ainda.</p>
        <% } else { %>

        <table>
            <thead>
                <tr>
                    <th>ID Animal</th>
                    <th>Nome</th>
                    <th>Abrigo</th>
                    <th>Serviço</th>
                    <th>Valor</th>
                    <th>Data</th>
                    <th>Observação</th>
                </tr>
            </thead>
            <tbody>
                <% for (AnimalServico as : historico) {
                       totalGeral += as.getServico().getValor(); %>
                <tr>
                    <td style="text-align:center;font-weight:600;">
                        #<%= as.getAnimal().getIdAnimal() %>
                    </td>
                    <td><%= as.getAnimal().getNomeAnimal() %></td>
                    <td>
                        <span class="badge-abrigo">
                            🏠 <%= as.getAnimal().getAbrigo().getNomeAbrigo() %>
                        </span>
                    </td>
                    <td><%= as.getServico().getNomeServico() %></td>
                    <td>R$ <%= String.format("%.2f", as.getServico().getValor()) %></td>
                    <td><%= sdf.format(as.getDataRealizacao()) %></td>
                    <td><%= as.getObservacao() != null && !as.getObservacao().isEmpty()
                                ? as.getObservacao() : "—" %></td>
                </tr>
                <% } %>
            </tbody>
            <tfoot>
                <tr style="font-weight:700;background:var(--verde-palido,#eaf3de);">
                    <td colspan="4" style="text-align:right;padding:10px;">
                        Total geral de serviços:
                    </td>
                    <td colspan="3" style="padding:10px;color:var(--verde-escuro,#27500a);font-size:1.05rem;">
                        R$ <%= String.format("%.2f", totalGeral) %>
                    </td>
                </tr>
            </tfoot>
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
