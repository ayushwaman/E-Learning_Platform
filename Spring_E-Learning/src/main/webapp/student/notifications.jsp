<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<div class="container mt-5">
    <h2>🔔 My Notifications</h2>
    <hr>

    <c:if test="${empty notifications}">
        <p>No notifications available.</p>
    </c:if>

    <ul class="list-group">
        <c:forEach var="note" items="${notifications}">
            <li class="list-group-item">
                ${note.message} 
                <small class="text-muted">(${note.createdAt})</small>
            </li>
        </c:forEach>
    </ul>
</div>
	
</body>
</html>