<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="p" class="com.demo.beans.Product"></jsp:useBean>
<%--<jsp:setProperty property="*" name="p"/>  --%>

<jsp:setProperty property="pid" name="p" param="pid" ></jsp:setProperty>
<jsp:setProperty property="pname" name="p" param="pname"></jsp:setProperty>
<jsp:setProperty property="qty" name="p"  param="qty'"></jsp:setProperty>
<jsp:setProperty property="price" name="p" param="price"></jsp:setProperty>



<h1>Product data:</h1>
Product Id: <jsp:getProperty property="pid" name="p"/>
Product Name: <jsp:getProperty property="pname" name="p"/>
Product Quantity: <jsp:getProperty property="qty" name="p"/>
Product Price: <jsp:getProperty property="price" name="p"/>
</body>
</html>