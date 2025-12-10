<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<%@include file="header.jsp" %>

<style>
.tabtheme {
	background-color: rgba(255, 255, 255, 0.6);
	color: gray;
	font-family: arial;
	font-weight: bold;
	height: 50px;
	border-radius: 10px;
	box-shadow: 5px 5px 5px black;
	width
	=80%;
}

body {
	background-image: url("home.jpg");
	background-repeat: no-repeat;
	background-size: 100%;
}

a {
	color: black;
	text-decoration: none;
}

.btntheme {
	background-color: black;
	color: black;
}

.texttheme {
	width: 200px;
}

.formtheme {
	height: 150px;
	width: 1158;
	background-image: url("Images/stuhome.jsp");
	background-color: white;
	background-size: 100%;
	background-repeat: no-repeat;
	box-shadow: 5px 5px 5px black;
	margin-top: 475;
	margin-left: 157;
}
</style>

<body>
<form action="" method="post">
<table class="formtheme" cellspacing="10px">
<tr>
<td> <input type="text" value="Name" name="uname"> </td>
</tr>

<tr>
<td> <input type="text" value="Password" name="pass"> </td>
</tr>

</table>

</form>
</body>
</html>