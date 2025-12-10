package in.sp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.jasper.tagplugins.jstl.core.Out;

import in.sp.model.MyModel;


@WebServlet("/loginform")
public class Loginctrl extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Loginctrl() {
        // TODO Auto-generated constructor stub
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email=request.getParameter("id");
		String pass=request.getParameter("pass");
		
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		MyModel model=new MyModel();
		int i=model.selectRecord(email, pass);
		
		if(i != 0) {
			out.println("<h3 style='color:blue'>login Succesfully </h3>");
			RequestDispatcher rd=request.getRequestDispatcher("/profile.jsp");
			rd.forward(request, response);
		}
		else {
			out.println("<h3 style='color:red'>Email and Password did't Matched </h3>");
			RequestDispatcher rd=request.getRequestDispatcher("/login.html");
			rd.include(request, response);
		}

		 
	}

}
