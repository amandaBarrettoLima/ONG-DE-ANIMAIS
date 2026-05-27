<%@page import="model.ServicoAdicional"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Atualizar Serviço</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>✏️ Atualizar Serviço</h2>
        <% ServicoAdicional s = (ServicoAdicional) request.getAttribute("s"); %>
        <form action="ManterServico" method="POST">
            <input type="hidden" name="btnop" value="EfetivaAtualiza">
            <input type="hidden" name="txtid" value="<%= s.getIdServico() %>">
            <div class="form-grid">
                <div class="form-group">
                    <label>Nome do Serviço</label>
                    <input type="text" name="txtnome" value="<%= s.getNomeServico() %>" required>
                </div>
                <div class="form-group">
                    <label>Descrição</label>
                    <input type="text" name="txtdescricao" value="<%= s.getDescricao() %>" required>
                </div>
                <div class="form-group">
                    <label>Valor (R$)</label>
                    <input type="number" step="0.01" name="txtvalor" value="<%= s.getValor() %>" required min="0">
                </div>
            </div>
            <div class="form-actions" style="margin-top:20px;">
                <button type="submit" class="btn btn-success">💾 Salvar</button>
                <a href="index.html" class="btn btn-back">Cancelar</a>
            </div>
        </form>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
