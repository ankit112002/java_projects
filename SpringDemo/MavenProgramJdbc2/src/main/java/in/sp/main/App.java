package in.sp.main;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import in.sp.resource.javaFile;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(javaFile.class);
		NamedParameterJdbcTemplate temp = context.getBean(NamedParameterJdbcTemplate.class);

		/*
		 * Map<String, Object> map=new HashMap<String, Object>(); map.put("key_name",
		 * "Vaishnavi"); map.put("key_id", 16); map.put("key_city", "Burhanpur");
		 * 
		 * String
		 * insert_sql_query="insert into student values(:key_name,:key_id,:key_city)";
		 * int i=temp.update(insert_sql_query, map); if(i>0) {
		 * System.out.println("Record Insert Successfully"); }else {
		 * System.out.println("Record Insert Not Successfully");
		 * 
		 * }
		 */
		/*
		 * Map<String, Object> map = new HashMap<String, Object>(); map.put("key_name",
		 * "Megha"); map.put("key_id", 16); String update_sql_query =
		 * "update student set name=:key_name where id=:key_id"; int i =
		 * temp.update(update_sql_query, map); if (i > 0) {
		 * System.out.println("Record Update Successfully"); } else {
		 * System.out.println("Record Update Not Successfully");
		 * 
		 * }
		 */
		/*
		 * Map<String, Object>map=new HashMap<String, Object>(); map.put("key_id", 16);
		 * 
		 * String delete_sql_query="delete from student where id=:key_id"; int
		 * i=temp.update(delete_sql_query, map); if(i>0) {
		 * System.out.println("Record Delete Succesfully"); }else {
		 * System.out.println("Record Delete Not Succesfully");
		 * 
		 * }
		 */
		
	}
}
