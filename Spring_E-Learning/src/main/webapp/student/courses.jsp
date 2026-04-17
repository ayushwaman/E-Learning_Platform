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
    <h2>📚 Available Courses</h2>
    <hr>

    <!-- Success/Error Messages -->
    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <div class="row">
        <c:forEach var="course" items="${courses}">
            <div class="col-md-4 mb-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">${course.title}</h5>
                        <p class="card-text">${course.description}</p>

                        <form action="${pageContext.request.contextPath}/student/enroll/${course.id}" method="post">
                            <button type="submit" class="btn btn-primary btn-sm">Enroll</button>
                        </form>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
	</div>
</body>
</html>