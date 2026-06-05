<%-- 
    Document   : login
    Created on : Jun 5, 2026, 12:45:49 AM
    Author     : Luka
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Prijava na sistem</h1>
        ${greska}
        <form action="/web-klk/login" method="POST">
            <div>
                Username: <input type="text" name="username" required="true">
            </div>
            <div>
                Password: <input type="password" name="password">
            </div>
            <button type="submit">Prijavi se </button>
            
            
        </form>
        
    </body>
</html>
