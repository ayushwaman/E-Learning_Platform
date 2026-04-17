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
        <div class="col-md-3 bg-primary text-white vh-100 p-4">
            <h3 class="mb-4">Instructor Panel</h3>
            <ul class="nav flex-column">
                <li class="nav-item"><a class="nav-link text-white" href="#">📚 My Courses</a></li>
                <li class="nav-item">
  					 <a class="nav-link text-white" href="${pageContext.request.contextPath}/dashboard/createcourse">➕ Create Course</a>
				</li>
                <li class="nav-item">
    				<a class="nav-link text-white" href="${pageContext.request.contextPath}/instructor/upload">📂 Upload Material</a>
				</li>
				<li class="nav-item">
   					<a class="nav-link text-white" href="${pageContext.request.contextPath}/instructor/sendNotification">📢 Send Notification</a>
				</li>
                <li class="nav-item"><a class="nav-link text-white" href="#">👩‍🎓 Students</a></li>
                <li class="nav-item"><a class="nav-link text-danger" href="/logout">🚪 Logout</a></li>
            </ul>
        </div>

        <!-- Content -->
        <div class="col-md-9 p-5">
            <h2>Welcome, ${instructor.name} 👋</h2>
            <hr>

            <!-- Courses -->
            <h4>My Created Courses</h4>
				<div class="row">
				    <c:forEach var="course" items="${courses}">
				        <div class="col-md-4 mb-3">
				            <div class="card shadow-sm">
				                <div class="card-body">
				                    <h5 class="card-title">${course.title}</h5>
				                    <p class="card-text">${course.description}</p>
				                    
				                    <c:if test="${not empty course.videoUrl}">
				                        <a href="${course.videoUrl}" target="_blank" class="btn btn-sm btn-outline-primary">Watch Video</a>
				                    </c:if>
				
				                    <a href="${pageContext.request.contextPath}/course/${course.id}" 
				                       class="btn btn-sm btn-primary">Manage</a>
				                       
				                        <form action="${pageContext.request.contextPath}/instructor/deleteCourse/${course.id}" 
						                      method="post" style="display:inline;">
						                    <button type="submit" class="btn btn-sm btn-danger"
						                            onclick="return confirm('Are you sure you want to delete this course?');">
						                        Delete
						                    </button>
						                </form>
				                </div>
				            </div>
				        </div>
				    </c:forEach>
				</div>

            <!-- Add New Course -->
            <h4 class="mt-4">Create a New Course</h4>
            <form action="/instructor/addCourse" method="post" class="mb-4">
                <input type="text" class="form-control mb-2" name="title" placeholder="Course Title" required>
                <textarea class="form-control mb-2" name="description" placeholder="Course Description" required></textarea>
                <button type="submit" class="btn btn-success">Create</button>
            </form>
        </div>
    </div>
</div>
</body>
</html>