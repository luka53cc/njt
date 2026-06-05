<%-- 
    Document   : main
    Created on : Jun 5, 2026, 12:59:26 AM
    Author     : Luka
--%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Ovo je main jsp</h1>
        ${applicationScope.users}
        
        <jsp:include page="fragments/logged.jsp" flush="true"/></br>
        <jsp:include page="fragments/allTasks.jsp" flush="true"/></br>
        <a href="/web-klk/task/add">DODAJ NOV TASK</a></br>
        
        <jsp:include page="fragments/allUsers.jsp" flush="true"/></br>
        <a href="/web-klk/logout">IZLOGUJ SE</a></br>
        
    </body>
</html>
