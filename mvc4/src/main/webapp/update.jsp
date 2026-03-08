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
<title>Update</title>
</head>

<body>

<h1>Update Employee</h1>

<form:form action="update"
modelAttribute="employee">

<form:hidden path="id"/>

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
value="Update">

</form:form>

<br>

<a href="register">

<button type="button">

Register New Employee

</button>

</a>

</body>
</html>