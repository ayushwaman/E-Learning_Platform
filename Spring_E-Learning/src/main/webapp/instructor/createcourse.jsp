<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Create Course</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <h2>Create a New Course</h2>
    <form action="${pageContext.request.contextPath}instructor/createCourse"  method="post">
        <div class="mb-3">
            <label for="title" class="form-label">Course Title</label>
            <input type="text" id="title" name="title" class="form-control" required>
        </div>

        <div class="mb-3">
            <label for="description" class="form-label">Description</label>
            <textarea id="description" name="description" class="form-control" required></textarea>
        </div>

        <div class="mb-3">
            <label for="videoUrl" class="form-label">YouTube Video Link</label>
            <input type="url" id="videoUrl" name="videoUrl" class="form-control" placeholder="https://youtube.com/..." />
        </div>

        <button type="submit" class="btn btn-success">Create Course</button>
        <a href="${pageContext.request.contextPath}instructor/dashboard" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>