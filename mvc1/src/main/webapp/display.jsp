<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<c:forEach var="s" items="${students}">

Name : ${s.name}

Email : ${s.email}

Phone : ${s.phone}

<br>

</c:forEach>

</body>
</html>