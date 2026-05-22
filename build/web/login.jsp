<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ONG Animais — Login</title>
    <link rel="stylesheet" href="css/estilo.css">
    <style>
        .login-wrapper {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background-color: var(--verde-fundo);
        }
        .login-card {
            background: var(--creme);
            border: 1px solid var(--borda);
            border-radius: 6px;
            padding: 40px 44px;
            width: 100%;
            max-width: 400px;
            box-shadow: 0 2px 12px var(--sombra);
        }
        .login-card h2 {
            font-family: 'Lora', serif;
            color: var(--verde-escuro);
            font-size: 1.25rem;
            margin-bottom: 6px;
            font-weight: 600;
        }
        .login-card p.subtitulo {
            font-size: 0.8rem;
            color: var(--texto-suave);
            margin-bottom: 28px;
            font-style: italic;
        }
        .login-card .form-group {
            margin-bottom: 16px;
        }
        .login-card .form-actions {
            margin-top: 24px;
        }
        .login-card .btn-primary {
            width: 100%;
            padding: 11px;
            font-size: 0.9rem;
        }
        .msg-error {
            margin-bottom: 18px;
        }
    </style>
</head>
<body>
    <div class="login-wrapper">
        <div class="login-card">

            <h2>? ONG Animais</h2>
            <p class="subtitulo">Sistema de Gerenciamento de Animais e Abrigos</p>

            <% if (request.getAttribute("message") != null) { %>
                <div class="msg-error">${message}</div>
            <% } %>

            <form action="Login" method="POST">
                <div class="form-group">
                    <label>Login</label>
                    <input type="text" name="txtlogin" placeholder="seu login" required />
                </div>
                <div class="form-group">
                    <label>Senha</label>
                    <input type="password" name="txtsenha" placeholder="sua senha" required />
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">Entrar</button>
                </div>
            </form>

        </div>
    </div>
</body>
</html>
