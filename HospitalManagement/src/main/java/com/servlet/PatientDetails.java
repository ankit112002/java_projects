package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/details")
public class PatientDetails extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		adminModel model=new adminModel();
		ArrayList<Patient> list=model.getAllPatients();
		
		
		   
		RequestDispatcher rd=request.getRequestDispatcher("details.jsp");
		request.setAttribute("LIST", list);
		rd.forward(request, response);
	}

}
