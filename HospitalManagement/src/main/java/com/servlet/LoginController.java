package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/checklogin")
public class LoginController extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String u = request.getParameter("username");
		String p = request.getParameter("password");

		PrintWriter out = response.getWriter();

		adminModel model = new adminModel();
		int i = model.checkLogin(u, p);

		if (i != 0) {
			
			HttpSession session=request.getSession();
			session.setAttribute("USER", u);
			response.sendRedirect("adminhome.jsp");
			return;
			
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("Login.jsp");
			request.setAttribute("msg", "invalid User Or PassWord");
			rd.forward(request, response);
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital", "root",
					"Ma@8878415545");
			PreparedStatement pr = con.prepareStatement("select * from data where username=? and password=?");
			pr.setString(1, u);
			pr.setString(2, p);

			ResultSet rs = pr.executeQuery();

			if (rs.next()) {
				response.sendRedirect("adminhome.jsp");

			} else {
				RequestDispatcher rd = request.getRequestDispatcher("Login.jsp");
				request.setAttribute("msg", "invalid");
				rd.forward(request, response);
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

	}
}
