<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Info-Form</title>
</head>
<body>
	<form:form action= "processForm" modelAttribute= "pet">
		Pet Name: <form:input path="name" />
		<br>
		<br>
		<input type="submit" value="Submit" />

	</form:form>


</body>
</html>