<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<h4 class="mt-4">Upload Material</h4>
<form action="${pageContext.request.contextPath}/instructor/uploadMaterial" 
      method="post" enctype="multipart/form-data">

    <div class="mb-2">
        <label>Select Course</label>
        <select name="courseId" class="form-control">
            <c:forEach var="course" items="${courses}">
                <option value="${course.id}">${course.title}</option>
            </c:forEach>
        </select>
    </div>

    <div class="mb-2">
        <input type="file" name="file" class="form-control" required>
    </div>

    <button type="submit" class="btn btn-primary">Upload</button>
</form>
</body>
</html>