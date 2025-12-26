<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>


<% 
String btn = request.getParameter("btn");
String uName = request.getParameter("user");
String pass =  request.getParameter("pass");

if(btn.equals("submit")){
	if(uName.equals("abc") && pass.equals("abc")){
		%>
		<p>Valid User</p>
		<%
	}else{
		%>
		<p>Invalid User</p>
		<%
	}
}
%>

</body>
</html>