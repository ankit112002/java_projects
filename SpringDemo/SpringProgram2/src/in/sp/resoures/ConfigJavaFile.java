package in.sp.resoures;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Student;

@Configuration
public class ConfigJavaFile {
	@Bean("std1")
	public Student createbeanobj() {

		Student st = new Student();
		st.setName("deepak");
		st.setRoll_no(121);
		st.setEmail("deepak@123");

		return st;
	}
}
