<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="/doRegister" method="post" >
      <h3>register now</h3>
      <p>Your name <span>*</span></p>
      <input type="text" name="name" placeholder="enter your name" required maxlength="50" class="box">
      <p>Your email <span>*</span></p>
      <input type="email" name="email" placeholder="enter your email" required maxlength="50" class="box">
      <p>Your password <span>*</span></p>
      <input type="password" name="password" placeholder="enter your password" required maxlength="20" class="box">
      <p>Confirm password <span>*</span></p>
      <input type="password" name="c_pass" placeholder="confirm your password" required maxlength="20" class="box">
       <label for="role_selection">Select your role</label> 
       <select id="role_selection" name="role">
        <option value="instructor">Instructor</option>
        <option value="student" selected>Student</option>
      </select> 
    <br><br>
      <input type="submit" value="register new" name="submit" class="btn">
   </form>

</body>
</html>