<%-- 
    Document   : index
    Created on : 15/12/2025, 1:44:56 p. m.
    Author     : Omar
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>Formulario de Login</h2>

<form action="RegistroServlet" method="post">
    Correo:
    <input type="email" name="correo" required><br><br>

    Contraseña:
    <input type="password" name="contrasena" required><br><br>

    <input type="submit" value="Ingresar">
</form>

<p>Fecha actual: <%= new java.util.Date() %></p>

</body>
</html>

