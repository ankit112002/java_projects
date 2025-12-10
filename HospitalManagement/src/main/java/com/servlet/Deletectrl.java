package com.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/deletectrl")
public class Deletectrl extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id=Integer.parseInt( request.getParameter("id"));
		adminModel model=new adminModel();
		int i=model.deleteRecord(id);
		
		ArrayList<Patient>list=model.getAllPatients();
		
		RequestDispatcher rd= request.getRequestDispatcher("details.jsp");
		if(i != 0)
		{
			request.setAttribute("msg", "Record Deleted Succcessfully");
			request.setAttribute("LIST", list);
		}else {
			request.setAttribute("msg", "Record Not Delected Succcessfully");
			request.setAttribute("LIST", list);

		}
		rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
