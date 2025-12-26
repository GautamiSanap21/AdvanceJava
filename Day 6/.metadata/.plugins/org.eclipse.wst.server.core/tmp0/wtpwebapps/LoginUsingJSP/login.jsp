<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<style>
.form{
border: 2px solid black;
margin: 30px;
padding: 10px;
text-align: center;
height: 200px;
width: 200px;
margin-left: 500px;
padding-top: 20px;
}
</style>
</head>
<body>

<%@include file="header.html" %>
<form action="Validation.jsp" class="form" target="blank">
UserName: <input type=text name=user id=user><br><br>
Password: <input type=text name=pass id=pass><br><br>
<button type="submit" name="btn" id="submit" value="submit">submit</button>
<button type="reset" name="btn" id="reset" value="reset">Reset</button>
</form>
<%@include file="footer.html" %>

</body>
</html>