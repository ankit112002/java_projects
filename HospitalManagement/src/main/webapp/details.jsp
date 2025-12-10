<%@page import="com.servlet.Patient"%>
<%@page import="java.util.ArrayList"%>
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
	<%
	ArrayList<Patient> li = (ArrayList<Patient>) request.getAttribute("LIST");
	%>
	<%
	String user = (String) session.getAttribute("USER");
	if (user != null) {
		out.print("<h3>Welcome " + user + "</h3>");
	} else {
		response.sendRedirect("Login.jsp");
	}
	%>
	<div class="jumbotron">
		<h2>PATIENT DETAILS</h2>
	</div>
	<%
	String m = (String) request.getAttribute("msg");
	if (m != null)
		out.print("<h3 style='color:blue;'>" + m + "</h3>");
	%>


	<div class="container">
		<table border="2" class="table">
			<thead class="thead thead dark">
				<th>ID</th>
				<th>NAME</th>
				<th>AGE</th>
				<th>DISEASE</th>
				<th>GENDER</th>
				<th>BLOOD GROUP</th>
				<th>MOBILE</th>
                <th>PHOTO</th>
                <th>DELECTION</th>
				<th>UPDATION</th>
			</thead>

			<%
			for (Patient pp : li) {
			%>
			<tr>
				<td><%=pp.getId()%></td>
				<td><%=pp.getName()%></td>
				<td><%=pp.getAge()%></td>
				<td><%=pp.getDisease()%></td>
				<td><%=pp.getGender()%></td>
				<td><%=pp.getBloodGroup()%></td>
				<td><%=pp.getMobile()%></td>
				<td> <img alt="" src="getImages?id=<%=pp.getId() %>"height="150" width="150" >  </td>
				
				<td><a href="deletectrl?id=<%=pp.getId()%>"
					class="btn btn-outline-danger"
					onclick="return confirm('are you sure To Delete This Record?')">DELETE</a></td>
				<td><a href="editctrl?id=<%=pp.getId()%>"
					class="btn btn-outline-primary">EDIT</a></td>
			</tr>
			<%
			}
			%>
		</table>


	</div>


</body>
</html>