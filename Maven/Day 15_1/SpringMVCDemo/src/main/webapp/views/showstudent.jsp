<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h1>${message}</h1>
<table border='2'>
<tr>
	<th>Student id</th>
	<th>Student Name</th>
	<th>DOB</th>
	<th>Marks</th>
	<th>Course id</th>
	<th>action</th>
</tr>
<c:forEach var="stud" items="${slist}">
<tr>
	<td>${stud.studid}</td>
	<td>${stud.studname}</td>
	<td>${stud.dob}</td>
	<td>${stud.marks}</td>
	<td>${stud.courseid}</td>
	<td><a href="deletestudent/${stud.studid}">delete</a>/<a href="editstudent/${stud.studid}">edit</a></td>
</tr>
</c:forEach>
</table>
<a href="addStudent">Add new Student</a>
</body>
</html>