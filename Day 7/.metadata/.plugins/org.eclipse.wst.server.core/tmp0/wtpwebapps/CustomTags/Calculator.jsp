<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@taglib prefix="calculate" uri="/mytag"%> 
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>Calculator</h1>
<%  
//String btn = request.getParameter("btn");
String btn = request.getParameter("btn");
int num1 = Integer.parseInt(request.getParameter("num1"));
int num2 = Integer.parseInt(request.getParameter("num2"));

%>

<calculate:calculateResult num1 = "<%= num1  %>" num2 = "<%= num2 %>" btn = "<%= btn %>"></calculate:calculateResult>


</body>
</html>