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
    <h2>Send Notification</h2>
    <form action="${pageContext.request.contextPath}/instructor/sendNotification" method="post">
        <div class="mb-3">
            <label for="studentId" class="form-label">Select Student</label>
            <select id="studentId" name="studentId" class="form-select" required>
                <c:forEach var="student" items="${students}">
                    <option value="${student.id}">${student.name} (${student.email})</option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label for="message" class="form-label">Message</label>
            <textarea id="message" name="message" class="form-control" required></textarea>
        </div>

        <button type="submit" class="btn btn-success">Send</button>
        <a href="${pageContext.request.contextPath}/instructor/dashboard" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>