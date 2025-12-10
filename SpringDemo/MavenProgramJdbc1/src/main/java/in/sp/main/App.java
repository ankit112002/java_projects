package in.sp.main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import in.sp.bean.Student;
import in.sp.resource.javaFile;
import mapper.StudentRowMapper;

public class App {
	public static void main(String[] args) {
		// String name = "Himanshu";
		// int id = 14;
		// String city = "Betul";
		ApplicationContext context = new AnnotationConfigApplicationContext(javaFile.class);
		JdbcTemplate template = context.getBean(JdbcTemplate.class);

		// String insert_sql_query = "insert into student values(?,?,?)";
		// int i = template.update(insert_sql_query, name, id, city);
		// if (i > 0) {
		// System.out.println("Record Insert Successfully");
		// } else {
		// System.out.println("Record Not Insert Successfully");

		// }
		/*
		 * String name = "Giriraj"; int id = 12; String update_sql_query =
		 * "update student set name=? where id=?"; int i =
		 * template.update(update_sql_query, name, id); if (i > 0) {
		 * System.out.println("Record Update Successfully"); } else {
		 * System.out.println("Record Not Update Successfully"); }
		 */
		
		/*
		 * int id = 12; String delete_sql_query = "delete from student where id=?"; int
		 * i = template.update(delete_sql_query,id); if (i > 0) {
		 * System.out.println("Record delete Successfully"); } else {
		 * System.out.println("Record Not delete Successfully"); }
		 */
		/*
		 * String select_sql_query="select * from student";
		 * List<Student>list=template.query(select_sql_query, new StudentRowMapper());
		 * for(Student li:list) { System.out.println("Name:-"+li.getName());
		 * System.out.println("ID:-"+li.getId());
		 * System.out.println("City:-"+li.getCity());
		 * System.out.println("----------------------"); }
		 */
		int id=13;
		String select_sql_query="select * from student where id=?";
		Student std= template.queryForObject(select_sql_query, new StudentRowMapper(),id);
		System.out.println("Name:-"+std.getName());
		System.out.println("ID:-"+std.getId());
		System.out.println("City:-"+std.getCity());
	}
}
