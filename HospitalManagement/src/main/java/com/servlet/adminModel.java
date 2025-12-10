package com.servlet;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class adminModel {
	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/";
	public static final String DB_NAME = "hospital";
	public static final String USER = "root";
	public static final String PASSWORD = "Ma@8878415545";

	public static Connection createConnection() {
		Connection con = null;
		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL + DB_NAME, USER, PASSWORD);
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return con;

	}

	public int checkLogin(String u, String p) {
		int i = 0;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement("select * from data where username=? and password=?");
			pr.setString(1, u);
			pr.setString(2, p);

			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				i = 1;
				System.out.println("Data mil gaya.");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return i;
	}

	public int patientadmit(Patient pt, InputStream im) {
		int i = 0;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement(
					"insert into register(pname,gender,age,disease,blood,mobile,photo) values(?,?,?,?,?,?,?)");
			pr.setString(1, pt.getName());
			pr.setString(2, pt.getGender());
			pr.setInt(3, pt.getAge());
			pr.setString(4, pt.getDisease());
			pr.setString(5, pt.getBloodGroup());
			pr.setString(6, pt.getMobile());
			pr.setBlob(7, im);

			i = pr.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return i;
	}

	public ArrayList<Patient> getAllPatients() {
		ArrayList<Patient> al = new ArrayList<Patient>();
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement("select * from register");

			ResultSet rs = pr.executeQuery();

			while (rs.next()) {
				Patient pt = new Patient(rs.getString("pname"), rs.getString("gender"), rs.getInt("age"),
						rs.getString("disease"), rs.getString("blood"), rs.getString("mobile"));
				pt.setId(rs.getInt("pid"));
				al.add(pt);

			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return al;
	}

	public int deleteRecord(int id) {
		int i = 0;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement("delete from register where pid=?");
			pr.setInt(1, id);

			i = pr.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return i;
	}

	public Patient getPatientRecord(int id) {
		Patient pt = null;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement("select * from register where pid=?");
			pr.setInt(1, id);

			ResultSet rs = pr.executeQuery();
			if (rs.next()) {
				pt = new Patient(rs.getString("pname"), rs.getString("gender"), rs.getInt("age"),
						rs.getString("disease"), rs.getString("blood"), rs.getString("mobile"));
				pt.setId(rs.getInt("pid"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return pt;
	}

	public int UpdateRecord(Patient pt, InputStream im) {
		int i = 0;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement(
					"update register set pname=?,gender=?,age=?,disease=?,blood=?,mobile=? ,photo=? where pid=?");

			pr.setString(1, pt.getName());
			pr.setString(2, pt.getGender());
			pr.setInt(3, pt.getAge());
			pr.setString(4, pt.getDisease());
			pr.setString(5, pt.getBloodGroup());
			pr.setString(6, pt.getMobile());
			pr.setInt(7, pt.getId());
			pr.setBlob(8, im);

			i = pr.executeUpdate();
		} catch (SQLException  e) {
			e.printStackTrace();
		}
		return i;
	}

	public byte[] getphoto(int id) {
		byte[] photo = null;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement("select photo from register where pid=?");
			pr.setInt(1, id);

			ResultSet rs = pr.executeQuery();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return photo;
	}

}
