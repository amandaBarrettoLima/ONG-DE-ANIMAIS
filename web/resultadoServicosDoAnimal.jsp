<%@page import="model.AnimalServico"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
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
        <%
            List<AnimalServico> historico = (List<AnimalServico>) request.getAttribute("historico");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            double total = 0;
            String nomeAnimal = (!historico.isEmpty()) ? historico.get(0).getAnimal().getNomeAnimal() : "Animal #" + request.getAttribute("idAnimal");
        %>
        <h2>🩺 Serviços Registrados — <%= nomeAnimal %></h2>

        <% if (historico == null || historico.isEmpty()) { %>
            <p style="color:var(--texto-suave);margin-top:12px;">Nenhum serviço registrado para este animal.</p>
        <% } else { %>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Serviço</th>
                    <th>Descrição</th>
                    <th>Valor</th>
                    <th>Data</th>
                    <th>Observação</th>
                </tr>
            </thead>
            <tbody>
                <% for (AnimalServico as : historico) {
                       total += as.getServico().getValor(); %>
                <tr>
                    <td><%= as.getIdAnimalServico() %></td>
                    <td><strong><%= as.getServico().getNomeServico() %></strong></td>
                    <td><%= as.getServico().getDescricao() %></td>
                    <td>R$ <%= String.format("%.2f", as.getServico().getValor()) %></td>
                    <td><%= sdf.format(as.getDataRealizacao()) %></td>
                    <td><%= as.getObservacao() != null ? as.getObservacao() : "—" %></td>
                </tr>
                <% } %>
            </tbody>
            <tfoot>
                <tr style="font-weight:700;background:var(--verde-palido);">
                    <td colspan="3" style="text-align:right;padding:10px;">Total gasto:</td>
                    <td colspan="3" style="padding:10px;color:var(--verde-escuro);">
                        R$ <%= String.format("%.2f", total) %>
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
