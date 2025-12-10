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
	width=80%;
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
.btntheme{
background-color: black;
color: black;
}
.texttheme{
width: 200px;
}
.formtheme{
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

	<form action="signup.jsp" method="post">
		<table class="formtheme" cellspacing="2px">
			<tr align="center">
				<td>ID</td>
				<td><input type="text" placeholder="enter id here" name="uid" class="texttheme">
				</td>
				<td>FULL NAME</td>
				<td><input type="text" placeholder="enter full name here"
					name="uname" class="texttheme"></td>
				<td>PASSWORD</td>
				<td><input type="password" placeholder="enter password here"
					name="password" class="texttheme"></td>
			</tr>
			<tr align="center">
				<td>EMAIL</td>
				<td><input type="email" placeholder="enter email here"
					name="mail" class="texttheme"></td>
				<td>CONTACT</td>
				<td><input type="number" placeholder="enter number here"
					name="cont" class="texttheme"></td>
				<td>DOB</td>
				<td><input type="date" placeholder="enter dob here" name="dob" class="texttheme">
				</td>
			</tr>
			<tr>
				<td>gender</td>
				<td><select name="gen" class="texttheme">
						<option>Select Gender</option>
						<option>male</option>
						<option>female</option>
						<option>other</option>
				</select></td>
				<td>Address</td>
				<td><textarea rows="" cols="" name="addr" class="texttheme"></textarea></td>
				<td>City</td>
				<td><select name="city" class="texttheme">
						<option>Select city</option>
						<option>Indore</option>
						<option>Dewas</option>
						<option>Ujjain</option>
						<option>other</option>
				</select></td>
			</tr>
			<tr align="center">
				<td><input type="submit" value="singup" class="texttheme"">
				</td>
			</tr>
		</table>


	</form>


</body>
</html>