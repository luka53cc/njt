<%@taglib prefix="c" uri="jakarta.tags.core"%>

    <table border="1">
        <thead>
            <tr>
                <th>Username</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="u" items="${applicationScope.users}">
            <tr>
                <td>${u.username}</td>
                <td>${u.online}</td>

            </tr>  
        </c:forEach>

        </tbody>
    </table>

    
