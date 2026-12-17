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
	<form:form action="processForm" modelAttribute="pet">
		<table>
			<tr>
				<td>Pet Name: </td>
				<td><form:input path="name" /> </td>
			</tr>
			<tr>
				<td>Species: </td>
				<td><form:select path="species" > 
					<form:option value="dog">Dog </form:option>
					<form:option value="cat">Cat </form:option>
					<form:option value="bird">Bird </form:option>
					<form:option value="rabbit">Rabbit </form:option>
				</form:select> </td>
			</tr>
			
			<tr>
				<td />
				<td><input type="submit" value="Submit" /> </td>
			</tr>
			
		</table>

	</form:form>


</body>
</html>