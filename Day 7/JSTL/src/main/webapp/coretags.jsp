<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib prefix="c" uri="http://java.sun.com/jstl/core_rt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<c:set var="i" value="12"></c:set>
	<c:out value="${i}"></c:out>
	<c:if test="${i>3}">
		i is greater than 3
	</c:if>
	<c:forEach var="j" begin="1" end="10" step="1">
		<c:if test="${j%2 == 0}">
			<h3>Value: ${j}</h3>
		 j is even
		 </c:if>
	</c:forEach>
	<c:forEach var="i" begin="1" end="20" step="1">
		<c:set var="isPrime"></c:set>
			<c:forEach var="j" begin="2" end="19" step="1">
			<c:if test="${i%j==0}">
			<h3>Value : ${i}</h3>
			i is not prime
			</c:if>
			</c:forEach>
	</c:forEach>

	<c:choose>
		<c:when test="${i==1}">Monday</c:when>
		<c:when test="${i==2}">Tuesday</c:when>
		<c:when test="${i==3}">Wednesday</c:when>
		<c:otherwise>Thursday</c:otherwise>
	</c:choose>
</body>
</html>