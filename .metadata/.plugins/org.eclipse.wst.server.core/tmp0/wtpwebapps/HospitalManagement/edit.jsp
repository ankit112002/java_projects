<%@page import="com.servlet.Patient"%>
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
			<h2>Patient Updation</h2>
		</div>
		<%
		Patient pp = (Patient) request.getAttribute("PTN");
		%>

		<form action="editctrl" method="post" enctype="multipart/form-data">

			<div class="form-group">
				<label for="exampleInputEmail1">Patient ID :-</label> <input
					type="text" class="form-control" id="exampleInputEmail1"
					aria-describedby="emailHelp" placeholder="Enter Name" name="pid"
					value="<%=pp.getId()%>" readonly="readonly">
			</div>
			<div class="form-group">
				<label for="exampleInputEmail1">Patient Name :-</label> <input
					type="text" class="form-control" id="exampleInputEmail1"
					aria-describedby="emailHelp" placeholder="Enter Name" name="pname"
					value="<%=pp.getName()%>">
			</div>
			GENDER:-
			<div class="form-group form-check">
				<input type="radio" class="form-check-input" id="exampleCheck1"
					name="gender" value="male"> <label class="form-check-label"
					for="exampleCheck1">Male</label>

			</div>
			<div class="form-group form-check">
				<input type="radio" class="form-check-input" id="exampleCheck1"
					name="gender" value="female"> <label
					class="form-check-label" for="exampleCheck1">Female</label>
			</div>

			<div class="form-group">
				<label for="exampleInputEmail1">Patient Age :-</label> <input
					type="number" class="form-control" id="exampleInputEmail1"
					aria-describedby="emailHelp" placeholder="Enter Age" name="age"
					value="<%=pp.getAge()%>">
			</div>
			<div class="form-group">
				<label for="exampleInputEmail1">Patient Disease :-</label> <input
					type="text" class="form-control" id="exampleInputEmail1"
					aria-describedby="emailHelp" placeholder="Enter Disease"
					name="disease" value="<%=pp.getDisease()%>">
			</div>
			Blood Group :- <select class="form-control" name="blood"
				value="<%=pp.getBloodGroup()%>">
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
					aria-describedby="emailHelp" placeholder="Enter Name" name="mobile"
					value="<%=pp.getMobile()%>">
			</div>

            <img alt="" src="getImages?id=<%=pp.getId() %>" height="150" width="150">
			<div class="form-group">
				<label for="exampleInputEmail1">Photo :-</label> <input type="file"
					class="form-control" id="exampleInputEmail1"
					aria-describedby="emailHelp" placeholder="Enter Name" name="photo">
			</div>
			<button type="submit" class="btn btn-primary">UPDATE</button>
		</form>



	</div>
</body>
</html>