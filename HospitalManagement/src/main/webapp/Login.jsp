<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<%@include file="FrontHeader.jsp"%>
<body>
	<div class="container">
		<h3 style='color:olive ;'>>LOGIN</h3>
		<%
		String m = (String) request.getAttribute("msg");

		if (m != null) {
		%>
		<h4 style='color: red;'>
			<%=m%>
		</h4>
		<%
		}
		%>
		<form action="checklogin" method="post">
			<div class="form-group">
				<label for="exampleInputEmail1">User Name</label> <input type="text"
					class="form-control" id="exampleInputEmail1"
					aria-describedby="emailHelp" placeholder="Enter User Name"
					name="username">
			</div>
			<div class="form-group">
				<label for="exampleInputPassword1">Password</label> <input
					type="password" class="form-control" id="exampleInputPassword1"
					placeholder="Password" name="password">
			</div>
			<button type="submit" class="btn btn-primary">Submit</button>

		</form>
	</div>
</body>
</html>