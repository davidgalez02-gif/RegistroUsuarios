<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registro de Usuarios</title>
</head>

<body>

<h2>Registro de Usuarios</h2>

<form action="RegistroServlet" method="post">

    <label>Documento:</label><br>
    <input type="text" name="documento"><br><br>

    <label>Nombres:</label><br>
    <input type="text" name="nombres"><br><br>

    <label>Apellidos:</label><br>
    <input type="text" name="apellidos"><br><br>

    <label>Correo:</label><br>
    <input type="email" name="correo"><br><br>

    <label>Teléfono:</label><br>
    <input type="text" name="telefono"><br><br>
    
    <label>Usuario:</label><br>
<input type="text" name="usuario"><br><br>

<label>Contraseña:</label><br>
<input type="password" name="password"><br><br>

    <input type="submit" value="Registrar">

</form>

</body>
</html>