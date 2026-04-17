<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="/login" method="post" >
      <h3>login now</h3>
      <p>your email <span>*</span></p>
      <input type="email" name="email" placeholder="enter your email" required maxlength="50" class="box">
      <p>your password <span>*</span></p>
      <input type="password" name="password" placeholder="enter your password" required maxlength="20" class="box">
       <label for="role_selection">Select your role</label> 
       <select id="role_selection" name="role">
        <option value="instructor">Instructor</option>
        <option value="student" selected>Student</option>
      </select> 
    <br><br>
      
      <input type="submit" value="login new" name="submit" class="btn">
   </form>
   
   <a href="register">New Register Here</a>
   
</body>
</html>