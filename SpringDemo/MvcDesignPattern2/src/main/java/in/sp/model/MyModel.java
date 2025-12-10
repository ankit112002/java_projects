package in.sp.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MyModel {
	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/";
	public static final String DB_NAME = "mvc_db";
	public static final String USER = "root";
	public static final String PASSWORD = "Ma@8878415545";

	public static Connection createConnection() {
		Connection con = null;
		try {
			Class.forName(DRIVER);
			con = DriverManager.getConnection(URL + DB_NAME, USER, PASSWORD);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public int insertrecord(String name, String email, String pass, String city) {
		int i = 0;
		try {
			Connection con = createConnection();
			PreparedStatement pr = con.prepareStatement("insert into information values(?,?,?,?)");
			pr.setString(1, name);
			pr.setString(2, email);
			pr.setString(3, pass);
			pr.setString(4, city);
			i = pr.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return i;
	}

	public int selectRecord(String email, String pass) {
      int i=0;
      try {
    	  Connection con=createConnection();
    	  PreparedStatement pr=con.prepareStatement("select * from information where email=? AND pass=?");
    	  pr.setString(1, email);
    	  pr.setString(2, pass);
    	  
    	  ResultSet rs=pr.executeQuery();
    	  if(rs.next()) {
    		  i=1;
    	  }
		
	} catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
		return i;
	}
}
