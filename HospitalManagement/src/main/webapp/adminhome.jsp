<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<%@include file="adminheader.jsp"%>
<body bgcolor="green">
	<%
	String user = (String) session.getAttribute("USER");
	if (user != null) {
		out.print("<h3>Welcome " + user + "</h3>");
	} else {
		response.sendRedirect("Login.jsp");
	}
	%>

	<h1>LOGIN SUCCESSFUL</h1>
</body>
</html>