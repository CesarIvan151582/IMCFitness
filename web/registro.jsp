<%-- 
    Document   : registro
    Created on : 8 mar. 2026, 22:43:57
    Author     : m2_iv
--%>

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro - IMC Fitness</title>
</head>
<body>
    <h2>Registro de Usuario</h2>
    <form action="registro" method="post">
        Nombre completo: <input type="text" name="nombre" required><br>
        Nombre de usuario: <input type="text" name="usuario" required><br>
        Edad: <input type="number" name="edad" min="15" required><br>
        Sexo: 
        <select name="sexo" required>
            <option value="M">Masculino</option>
            <option value="F">Femenino</option>
        </select><br>
        Estatura (m): <input type="number" step="0.01" name="estatura" min="1" max="2.5" required><br>
        Email: <input type="email" name="email" required><br>
        Contraseña: <input type="password" name="password" required><br>
        <input type="submit" value="Registrarse">
    </form>

    <p style="color:red;">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
    </p>
</body>
</html>

