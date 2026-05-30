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
        .badge-abrigo{display:inline-block;background:var(--verde-palido,#eaf3de);color:var(--verde-escuro,#27500a);border-radius:12px;padding:2px 10px;font-size:0.78rem;font-weight:600}
        .badge-pag{display:inline-block;border-radius:10px;padding:2px 8px;font-size:0.78rem;font-weight:500}
        .pix{background:#E8F5E9;color:#1B5E20}
        .credito{background:#FFF3E0;color:#E65100}
        .debito{background:#E3F2FD;color:#0D47A1}
        .dinheiro{background:#F3E5F5;color:#4A148C}
        .totais{display:grid;grid-template-columns:repeat(auto-fill,minmax(140px,1fr));gap:10px;margin-bottom:20px}
        .total-card{padding:12px 16px;border-radius:8px;border:1px solid var(--borda)}
        .total-card label{font-size:0.75rem;color:var(--texto-suave);display:block;margin-bottom:4px}
        .total-card strong{font-size:1rem;color:var(--verde-escuro)}
    </style>
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>📋 Histórico Geral — Controle Financeiro</h2>
        <%
            List<AnimalServico> historico = (List<AnimalServico>) request.getAttribute("historico");
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            double totalGeral = 0, totalPix = 0, totalCredito = 0, totalDebito = 0, totalDinheiro = 0;
            if (historico != null) {
                for (AnimalServico as : historico) {
                    double v = as.getValorPago();
                    totalGeral += v;
                    String fp = as.getFormaPagamento() != null ? as.getFormaPagamento().toLowerCase() : "";
                    if (fp.contains("pix"))      totalPix      += v;
                    else if (fp.contains("cred")) totalCredito  += v;
                    else if (fp.contains("deb"))  totalDebito   += v;
                    else                          totalDinheiro += v;
                }
            }
        %>

        <!-- Cards de totais por forma de pagamento -->
        <div class="totais">
            <div class="total-card">
                <label>⚡ Pix</label>
                <strong>R$ <%= String.format("%.2f", totalPix) %></strong>
            </div>
            <div class="total-card">
                <label>💳 Crédito</label>
                <strong>R$ <%= String.format("%.2f", totalCredito) %></strong>
            </div>
            <div class="total-card">
                <label>💳 Débito</label>
                <strong>R$ <%= String.format("%.2f", totalDebito) %></strong>
            </div>
            <div class="total-card">
                <label>💵 Dinheiro</label>
                <strong>R$ <%= String.format("%.2f", totalDinheiro) %></strong>
            </div>
            <div class="total-card" style="border-color:var(--verde-escuro)">
                <label>💰 Total Geral</label>
                <strong style="font-size:1.1rem">R$ <%= String.format("%.2f", totalGeral) %></strong>
            </div>
        </div>

        <% if (historico == null || historico.isEmpty()) { %>
            <p style="color:var(--texto-suave);">Nenhum serviço registrado ainda.</p>
        <% } else { %>
        <table>
            <thead>
                <tr>
                    <th>ID Animal</th>
                    <th>Nome</th>
                    <th>Abrigo</th>
                    <th>Serviço</th>
                    <th>Valor Pago</th>
                    <th>Pagamento</th>
                    <th>Data</th>
                    <th>Observação</th>
                </tr>
            </thead>
            <tbody>
                <% for (AnimalServico as : historico) {
                       String fp = as.getFormaPagamento() != null ? as.getFormaPagamento().toLowerCase() : "";
                       String cls = fp.contains("pix") ? "pix" : fp.contains("cred") ? "credito" : fp.contains("deb") ? "debito" : "dinheiro";
                       String icon = fp.contains("pix") ? "⚡" : fp.contains("cred") ? "💳" : fp.contains("deb") ? "💳" : "💵";
                %>
                <tr>
                    <td style="text-align:center;font-weight:600;">#<%= as.getAnimal().getIdAnimal() %></td>
                    <td><strong><%= as.getAnimal().getNomeAnimal() %></strong></td>
                    <td><span class="badge-abrigo">🏠 <%= as.getAnimal().getAbrigo().getNomeAbrigo() %></span></td>
                    <td><%= as.getServico().getNomeServico() %></td>
                    <td>R$ <%= String.format("%.2f", as.getValorPago()) %></td>
                    <td><span class="badge-pag <%= cls %>"><%= icon %> <%= as.getFormaPagamento() %></span></td>
                    <td><%= sdf.format(as.getDataRealizacao()) %></td>
                    <td><%= as.getObservacao() != null && !as.getObservacao().isEmpty() ? as.getObservacao() : "—" %></td>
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
