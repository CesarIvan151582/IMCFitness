<%-- 
    Document   : login
    Created on : 8 mar. 2026, 23:25:33
    Author     : m2_iv
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Login-IMC Fitness</title>
    </head>
    <body>
        <h1>Iniciar Sesion</h1>
        <form action="login" method="post">
            Nombre de usuario: <input type="text" name="usuario" requiered><br><!-- comment -->
            Contraseña: <input type="password" name="password" required><br>
            <input type="submit" value="Ingresar">  
        </form>
        
        <p style="color:red;">
            <%= request.getAttribute("error") != null ?request.getAttribute("error") : "" %>
        </p>
    </body>
</html>
