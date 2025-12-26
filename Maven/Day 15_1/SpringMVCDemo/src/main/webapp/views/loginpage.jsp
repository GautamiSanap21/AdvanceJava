<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h3>${message}</h3>
<form action="/SpringMVCDemo/login/validateUser" method="post">
Enter Username:<input type="text" name="uname" id="uname" value="uname"><br>
Enter Password:<input type="text" name="pass" id="pass" value="pass"><br>
<button type="submit" name="btn" id="btn" value="btn">Login</button>
</form>

<a href="registerme">Register me?</a>
<a href="#">Forgot password?</a>
</body>
</html>