<%@page import="javax.swing.text.Document"%>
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
		float num1 = Float.parseFloat(request.getParameter("num1"));
		float num2 = Float.parseFloat(request.getParameter("num2"));
		String btn = request.getParameter("btn");
		float result;
	
		if (btn.equals("add")) {
			result = num1 + num2;
	%>
				<h1> Addition is <%=result%></h1>
	<%
		} else if (btn.equals("subtract")) {
		result = num1 - num2;
	%>
				<h1> Subtraction is <%=result%></h1>
	<%
		} else if (btn.equals("multiply")) {
		result = num1 * num2;
	%>
				<h1> Multiplication is <%=result%></h1>
	<%
		} else if (btn.equals("divide")) {
		result = (num1 / num2);
				%>
				<h1> Division is <%=result%></h1>
				<%
		}
	%>
</body>
</html>