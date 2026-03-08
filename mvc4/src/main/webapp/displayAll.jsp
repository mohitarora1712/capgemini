<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display</title>
</head>

<body>

	<table border="1">

		<tr>

			<th>ID</th>
			<th>NAME</th>
			<th>EMAIL</th>
			<th>PHONE</th>
			<th>UPDATE</th>
			<th>DELETE</th>

		</tr>

		<c:forEach var="e" items="${list}">

			<tr>

				<td>${e.id}</td>
				<td>${e.name}</td>
				<td>${e.email}</td>
				<td>${e.phone}</td>

				<td><a href="updatePage?id=${e.id}"> Update </a></td>

				<td><a href="delete?id=${e.id}"> Delete </a></td>

			</tr>

		</c:forEach>

	</table>

	<br>

	<a href="register">

		<button type="button">Register New Employee</button>

	</a>

</body>
</html>