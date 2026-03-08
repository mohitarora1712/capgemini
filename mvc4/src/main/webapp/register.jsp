<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib
uri="http://www.springframework.org/tags/form"
prefix="form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>

<body>

<h1>Registration Form</h1>

<form:form action="save"
modelAttribute="employee">

Name:
<form:input path="name"/>

<br>

Phone:
<form:input path="phone"/>

<br>

Email:
<form:input path="email"/>

<br>

<input type="submit"
value="Register">

</form:form>

<br>

<a href="findAll">

<button type="button">

Display All Employees

</button>

</a>

</body>
</html>