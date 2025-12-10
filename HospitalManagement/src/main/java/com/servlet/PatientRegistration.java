package com.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;


@WebServlet("/Control")
@MultipartConfig(maxFileSize = 2000000)
public class PatientRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("pname");
		String gender=request.getParameter("gender");
		int age=Integer.parseInt(request.getParameter("age"));
		String disease=request.getParameter("disease");
		String blood=request.getParameter("blood");
		String mobile=request.getParameter("mobile");
		
		Part imgpart= request.getPart("photo");
	    InputStream im=imgpart.getInputStream();
	    
		
		
		Patient pt=new Patient(name,gender,age,disease,blood,mobile);
		adminModel model=new adminModel();
		int i=model.patientadmit(pt,im);
		
		RequestDispatcher rd= request.getRequestDispatcher("register.jsp");
		
		if(i != 0)
		{
			request.setAttribute("msg", "Patient Admission Successfully Submitted");
			
		}
		else
		{
			request.setAttribute("msg", "Patient Admission Not Successfully Submitted");
	
		}
		rd.forward(request, response);
		
	}

}
