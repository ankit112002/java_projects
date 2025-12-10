package mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import in.sp.bean.Student;

public class StudentRowMapper implements RowMapper<Student>
{
public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
	// TODO Auto-generated method stub
	Student st=new Student();
	st.setName(rs.getString("name"));
	st.setId(rs.getInt("id"));
	st.setCity(rs.getString("city"));
	return st;
}
}
