package in.sp.resource;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;
import in.sp.bean.Subject;

@Configuration
public class javaFile 
{
	@Bean
	public Address createobj1() {
		Address add=new Address();
		add.setHouseno(90);
		add.setCity("indore");
		add.setPincode(452016);
		return add;
	}
	@Bean
	public Address createobj21() {
		Address add=new Address();
		add.setHouseno(10);
		add.setCity("bhopal");
		add.setPincode(452016);
		return add;
	}
	@Bean
	public Student createobj2() {
		Student st=new Student();
		st.setName("ankit");
		st.setId(12);
		//st.setAdd(createobj1());
	   //st.setSubjects(createob3() );
		return st;
	}
	@Bean
	public Subject createob3() {
		Subject sb=new Subject();
		List<String> sublist=new ArrayList<String>();
		sublist.add("java");
		sublist.add("pythan");
		sublist.add("c##");
		sb.setSubjects(sublist);
		return sb;
		
	}
  
}
