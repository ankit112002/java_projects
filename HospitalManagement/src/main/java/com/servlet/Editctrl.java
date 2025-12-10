package com.servlet; 

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;


@WebServlet("/editctrl")
@MultipartConfig(maxFileSize = 2000000)
public class Editctrl extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt(request.getParameter("id"));
		
		adminModel model=new adminModel();
		Patient pt=model.getPatientRecord(id);
		
		RequestDispatcher rd=request.getRequestDispatcher("edit.jsp");
		request.setAttribute("PTN", pt);
		rd.forward(request, response);
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt( request.getParameter("pid"));
		String name=request.getParameter("pname");
		String gender=request.getParameter("gender");
		int age=Integer.parseInt(request.getParameter("age"));
		String disease=request.getParameter("disease");
		String blood=request.getParameter("blood");
		String mobile=request.getParameter("mobile");
		
		Part imgpart=request.getPart("photo");
		InputStream im=null;
		if(imgpart.getSize()>0) {
			im=imgpart.getInputStream();
		}
		
		Patient pt=new Patient(name,gender,age,disease,blood,mobile);
		pt.setId(id);
		
		adminModel model=new adminModel();
		int i=model.UpdateRecord(pt,im);
		
		ArrayList<Patient>list=model.getAllPatients();
		
		RequestDispatcher rd=request.getRequestDispatcher("details.jsp");
		if(i != 0) {
			request.setAttribute("msg", "Record Upadated Successfully");
			request.setAttribute("LIST", list);
		}else {
			request.setAttribute("msg", "Record Not Upadated Successfully");
			request.setAttribute("LIST", list);
		}
		rd.forward(request, response);
	}

}
