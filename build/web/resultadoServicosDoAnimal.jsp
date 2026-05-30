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
            String totalPago     = (String) request.getAttribute("totalPago");
            String tipoPagamento = (String) request.getAttribute("tipoPagamento");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String nomeAnimal = (!historico.isEmpty())
                ? historico.get(0).getAnimal().getNomeAnimal()
                : "Animal #" + request.getAttribute("idAnimal");
        %>

        <h2>🩺 Serviços Registrados — <%= nomeAnimal %></h2>

        <% if (totalPago != null) { %>
        <div class="detalhe-box" style="margin-bottom:20px;">
            <div class="detalhe-item">
                <label>Forma de Pagamento</label>
                <span><%= tipoPagamento %></span>
            </div>
            <div class="detalhe-item">
                <label>Total Pago</label>
                <span><strong style="color:var(--verde-escuro);font-size:1.1rem;"><%= totalPago %></strong></span>
            </div>
        </div>
        <% } %>

        <% if (historico == null || historico.isEmpty()) { %>
            <p style="color:var(--texto-suave);">Nenhum serviço registrado para este animal.</p>
        <% } else { %>
        <table>
            <thead>
                <tr>
                    <th>Serviço</th>
                    <th>Valor Cobrado</th>
                    <th>Pagamento</th>
                    <th>Data</th>
                    <th>Observação</th>
                </tr>
            </thead>
            <tbody>
                <% for (AnimalServico as : historico) { %>
                <tr>
                    <td><strong><%= as.getServico().getNomeServico() %></strong></td>
                    <td>R$ <%= String.format("%.2f", as.getValorPago()) %></td>
                    <td>
                        <%
                            String pag = as.getFormaPagamento();
                            String icon = "dinheiro".equalsIgnoreCase(pag) ? "💵" :
                                          "pix".equalsIgnoreCase(pag)      ? "⚡" :
                                          "credito".equalsIgnoreCase(pag)  ? "💳" : "💳";
                        %>
                        <%= icon %> <%= pag %>
                    </td>
                    <td><%= sdf.format(as.getDataRealizacao()) %></td>
                    <td><%= as.getObservacao() != null && !as.getObservacao().isEmpty()
                                ? as.getObservacao() : "—" %></td>
                </tr>
                <% } %>
            </tbody>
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
