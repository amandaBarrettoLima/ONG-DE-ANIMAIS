<%@page import="model.Animal"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Atualizar Animal</title>
    <link rel="stylesheet" href="css/estilo.css">
</head>
<body>
<header>
    <div class="logo">🐾</div>
    <div><h1>ONG Animais</h1><p>Sistema de Gerenciamento</p></div>
</header>
<div class="container">
    <div class="card">
        <h2>✏️ Atualizar Animal</h2>
        <%
            Animal a = (Animal) request.getAttribute("a");
            if (a != null && a.getNomeAnimal() != null) {
                String dataFormatada = "";
                if (a.getDataEntrada() != null) {
                    dataFormatada = new SimpleDateFormat("yyyy-MM-dd").format(a.getDataEntrada());
                }
        %>
        <form action="ManterAnimal" method="POST">
            <input type="hidden" name="btnop" value="EfetivaAtualiza">
            <input type="hidden" name="txtid" value="<%= a.getIdAnimal() %>">
            <div class="form-grid">
                <div class="form-group">
                    <label>Nome</label>
                    <input type="text" name="txtnome" value="<%= a.getNomeAnimal() %>" required>
                </div>
                <div class="form-group">
                    <label>Espécie</label>
                    <input type="text" name="txtespecie" value="<%= a.getEspecie() %>" required>
                </div>
                <div class="form-group">
                    <label>Raça</label>
                    <input type="text" name="txtraca" value="<%= a.getRaca() %>" required>
                </div>
                <div class="form-group">
                    <label>Idade</label>
                    <input type="number" name="txtidade" value="<%= a.getIdade() %>" required>
                </div>
                <div class="form-group">
                    <label>Sexo</label>
                    <select name="txtsexo">
                        <option value="Macho"  <%= a.getSexo().equals("Macho")  ? "selected" : "" %>>Macho</option>
                        <option value="Fêmea" <%= a.getSexo().equals("Fêmea") ? "selected" : "" %>>Fêmea</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Peso (kg)</label>
                    <input type="number" step="0.1" name="txtpeso" value="<%= a.getPeso() %>" required>
                </div>
                <div class="form-group">
                    <label>Vacinado</label>
                    <select name="txtvacinado">
                        <option value="1" <%= a.getVacinado()  ? "selected" : "" %>>Sim</option>
                        <option value="0" <%= !a.getVacinado() ? "selected" : "" %>>Não</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Data de Entrada</label>
                    <input type="date" name="txtdataentrada" value="<%= dataFormatada %>" required>
                </div>
                <div class="form-group">
                    <label>Cor</label>
                    <input type="text" name="txtcor" value="<%= a.getCor() %>" required>
                </div>
                <div class="form-group">
                    <label>ID do Abrigo</label>
                    <input type="number" name="txtidabrigo"
                           value="<%= a.getAbrigo() != null ? a.getAbrigo().getIdAbrigo() : "" %>" required>
                </div>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-success">💾 Salvar Alterações</button>
                <a href="index.html" class="btn btn-back">⬅️ Cancelar</a>
            </div>
        </form>
        <% } else { %>
        <div class="msg-error">Animal não encontrado.</div>
        <a href="index.html" class="btn btn-back">⬅️ Voltar</a>
        <% } %>
    </div>
</div>
<footer>🐾 ONG Animais — Sistema de Gestão</footer>
</body>
</html>
