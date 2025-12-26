<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Mini Calculator</title>
<style>
.calc{
border: 2px solid black;
border-radius: 20px;
padding: 20px;
margin: 20px;
text-align: center;
width: 250px;
height: auto;
margin-left: 37%;
}
</style>
</head>
<body>
<%@include file="header.html" %>

<form action="result.jsp" class="calc">
Enter Number: <input type="text" name="num1"><br><br>
Enter Number: <input type="text" name="num2"><br><br>
<button type="submit" name="btn" value="add">Add</button>
<button type="submit" name="btn" value="subtract">Subtract</button>
<button type="submit" name="btn" value="multiply">Multiply</button>
<button type="submit" name="btn" value="divide">Division</button>
</form>

<%@include file="footer.html" %>
</body>
</html>