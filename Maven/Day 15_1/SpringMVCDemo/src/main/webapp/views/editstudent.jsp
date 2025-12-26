<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="/SpringMVCDemo/student/updateStudent" method="post">
Student Id : <input type="text" name="studid" id="studid" value=${stud.studid} readonly><br>
Student Name : <input type="text" name="studname" id="studname" value=${stud.studname}><br>
Student DOB : <input type="date" name="dob" id="dob" value=${stud.dob}><br>
Student Marks : <input type="text" name="marks" id="marks" value=${stud.marks}><br>
Student Course id : <input type="text" name="courseid" id="courseid" value=${stud.courseid}><br>
<button type="submit" name="btn" id="update" value="update">Update Student</button>

</form>
</body>
</html>