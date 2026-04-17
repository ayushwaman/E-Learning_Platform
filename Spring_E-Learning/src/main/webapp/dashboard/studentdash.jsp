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
	
	<div class="container-fluid">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 bg-dark text-white vh-100 p-4">
            <h3 class="mb-4">Student Panel</h3>
            <ul class="nav flex-column">
                <li class="nav-item"><a class="nav-link text-white" href="#">📚 My Courses</a></li>
                <li class="nav-item"><a class="nav-link text-white" href="#">📈 Progress</a></li>
                <li class="nav-item"><a class="nav-link text-white" href="#">📂 Materials</a></li>
                <li class="nav-item">
   					<a class="nav-link text-white" href="${pageContext.request.contextPath}/student/notifications">🔔 Notifications</a>
				</li>
				<li class="nav-item">
				    <a class="nav-link text-white" href="/student/courses">📝 Enroll in Courses</a>
				</li>
                <li class="nav-item"><a class="nav-link text-danger" href="/logout">🚪 Logout</a></li>
            </ul>
        </div>

        <!-- Content -->
        <div class="col-md-9 p-5">
            <h2>Welcome, ${student.name} 👋</h2>
            <hr>

            <!-- Courses -->
            <h4>My Enrolled Courses</h4>
            <div class="row">
                <c:forEach var="course" items="${courses}">
                    <div class="col-md-4 mb-3">
                        <div class="card shadow-sm">
                            <div class="card-body">
                                <h5 class="card-title">${course.title}</h5>
                                <p class="card-text">${course.description}</p>
                                <a href="/course/${course.id}" class="btn btn-primary btn-sm">Open</a>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <!-- Progress -->
            <h4 class="mt-4">Progress Overview</h4>
            <div class="progress">
                <div class="progress-bar bg-success" role="progressbar" style="width: ${progress}%;"></div>
            </div>
        </div>
    </div>
</div>
	
</body>
</html>