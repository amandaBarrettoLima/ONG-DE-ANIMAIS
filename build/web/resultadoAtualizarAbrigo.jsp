<%@page import="model.Abrigo"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Atualizar Abrigo</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>✏️ Atualizar Abrigo</h2>
        <%
            Abrigo a = (Abrigo) request.getAttribute("a");
            if (a != null && a.getNomeAbrigo() != null) {
        %>
        <form action="ManterAbrigo" method="POST">
            <input type="hidden" name="btnop" value="EfetivaAtualiza">
            <input type="hidden" name="txtid" value="<%= a.getIdAbrigo() %>">
            <div class="form-grid">
                <div class="form-group">
                    <label>Nome do Abrigo</label>
                    <input type="text" name="txtnome" value="<%= a.getNomeAbrigo() %>" required>
                </div>
                <div class="form-group">
                    <label>Telefone</label>
                    <input type="text" name="txttelefone" value="<%= a.getTelefone() %>" required>
                </div>
                <% if (a.getEndereco() != null) { %>
                <div class="form-group">
                    <label>Rua</label>
                    <input type="text" name="txtrua" value="<%= a.getEndereco().getRua() %>" required>
                </div>
                <div class="form-group">
                    <label>Número</label>
                    <input type="number" name="txtnumero" value="<%= a.getEndereco().getNumero() %>" required>
                </div>
                <div class="form-group">
                    <label>Cidade</label>
                    <input type="text" name="txtcidade" value="<%= a.getEndereco().getCidade() %>" required>
                </div>
                <div class="form-group">
                    <label>CEP</label>
                    <input type="text" name="txtcep" value="<%= a.getEndereco().getCep() %>" required>
                </div>
                <% } %>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-success">💾 Salvar Alterações</button>
                <a href="index.html" class="btn btn-back">⬅️ Cancelar</a>
            </div>
        </form>
        <% } else { %>
        <div class="msg-error">Abrigo não encontrado.</div>
        <a href="index.html" class="btn btn-back">⬅️ Voltar</a>
        <% } %>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
