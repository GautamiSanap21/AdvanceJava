<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<table >
		<tr>
			<th>pid</th>
			<th>pname</th>
			<th>qty</th>
			<th>price</th>
			<th>mfgdate</th>
			<th>cid</th>
		</tr>
		<c:forEach var="prod" items="${plist}">
		<tr>
			<td>${prod.pid}</td>
			<td>${prod.pname}</td>
			<td>${prod.qty}</td>
			<td>${prod.price}</td>
			<td>${prod.mfgdate}</td>
			<td>${prod.cid}</td>
		</tr>
		</c:forEach>
	</table>
</body>
</html>