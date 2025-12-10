package in.sp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.sp.model.MyModel;


@WebServlet("/regisform")
public class Regiterctrl extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public Regiterctrl() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name1");
		String email=request.getParameter("id");
		String pass=request.getParameter("pass");
		String city=request.getParameter("city1");
		
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		MyModel model=new MyModel();
		int i=model.insertrecord(name,email,pass,city);
		if(i>0) {
			out.println("<h3 style='color:blue'> Record Inserted Suceessfully </h3>");
			RequestDispatcher rd=request.getRequestDispatcher("/login.html");
			rd.include(request, response);
			
		}else {
			out.println("<h3 style='color:red'> Record Inserted Not Suceessfully </h3>");
			RequestDispatcher rd=request.getRequestDispatcher("/register.html");
			rd.include(request, response);
		}
	}

}
