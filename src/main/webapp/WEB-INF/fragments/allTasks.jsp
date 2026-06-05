<%@taglib prefix="c" uri="jakarta.tags.core"%>
    <table border="1">
        <thead>
            <tr>
                <th>Username</th>
                <th>Task</th>
                <th>Akcije</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="t" items="${sessionScope.user.tasks}">
            <tr>
                <td>${user.username}</td>
                <td>${t}</td>
                <td>
                    <a href="/web-klk/task/izmeni/${t.naziv}">izmeni</a></br>
                    <a href="/web-klk/task/obrisi/${t.naziv}">obrisi</a></br>
                    <a href="/web-klk/task/promeni-status/${t.naziv}">promeni status</a></br>
                    
                </td>
            </tr>  
        </c:forEach>

        </tbody>
    </table>

