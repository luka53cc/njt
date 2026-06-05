<%-- 
    Document   : izmeni
    Created on : Jun 5, 2026, 1:47:50 AM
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
        <h1>Hello World!</h1>
        <form action="/web-klk/edit" method="POST">
            <div>
                Naziv: <input type="text" name="naziv" value="${sessionScope.task.naziv}"/>
            </div>
            <div>
                Opis: <input type="text" name="opis" value="${sessionScope.task.opis}"/>
            </div>
            <button type="submit">Izmeni </button>
            
            
        </form>
        <jsp:include page="../fragments/allUsers.jsp" flush="true"/>

    </body>
    
</html>
