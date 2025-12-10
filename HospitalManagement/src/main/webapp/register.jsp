<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<%@include file="adminheader.jsp"%>
<body>
	<div class="container">
	<%
	String user = (String) session.getAttribute("USER");
	if (user != null) {
		out.print("<h3>Welcome " + user + "</h3>");
	} else {
		response.sendRedirect("Login.jsp");
	}
	%>
		<div class="jumbotron">
			<h2>Patient Admission</h2>
		</div>

	</div>
	<h2>
		<%
		String m = (String) request.getAttribute("msg");
		if (m != null)
			out.print(m);
		%>

	</h2>
	   
	<form action="Control"method="post" enctype="multipart/form-data">
		<div class="form-group">
			<label for="exampleInputEmail1">Patient Name :-</label> <input
				type="text" class="form-control" id="exampleInputEmail1"
				aria-describedby="emailHelp" placeholder="Enter Name" name="pname">
		</div>
		GENDER:-
		<div class="form-group form-check">
			<input type="radio" class="form-check-input" id="exampleCheck1"
				name="gender" value="male"> 
				<label class="form-check-label"
				for="exampleCheck1" >Male</label>
				
		</div>
		<div class="form-group form-check">
			<input type="radio" class="form-check-input" id="exampleCheck1"
				name="gender" value="female"> <label class="form-check-label"
				for="exampleCheck1" >Female</label>
		</div>
		
		<div class="form-group">
			<label for="exampleInputEmail1">Patient Age :-</label> <input
				type="number" class="form-control" id="exampleInputEmail1"
				aria-describedby="emailHelp" placeholder="Enter Age" name="age">
		</div>
		<div class="form-group">
			<label for="exampleInputEmail1">Patient Disease :-</label> <input
				type="text" class="form-control" id="exampleInputEmail1"
				aria-describedby="emailHelp" placeholder="Enter Disease"
				name="disease">
		</div>
		Blood Group :- <select class="form-control" name="blood">
			<option value="A+">A+</option>
			<option value="O+">O+</option>
			<option value="A-">A-</option>
			<option value="O-">O-</option>
			<option value="B+">B+</option>
			<option value="B-">B-</option>
			<option value="AB+">AB+</option>
		</select> 
		<div class="form-group">
			<label for="exampleInputEmail1">Mobile No :-</label> <input
				type="mobile" class="form-control" id="exampleInputEmail1"
				aria-describedby="emailHelp" placeholder="Enter Name" name="mobile">
		</div>
		<div class="form-group">
			<label for="exampleInputEmail1">Photo :-</label> <input
				type="file" class="form-control" id="exampleInputEmail1"
				aria-describedby="emailHelp" placeholder="Enter Name" name="photo">
		</div>
      <button type="submit" class="btn btn-primary">Register</button>
	</form>
</body>
</html>