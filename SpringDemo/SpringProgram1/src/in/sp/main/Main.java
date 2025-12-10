package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.beans.Student;

public class Main {
	public static void main(String[] args) {
		String config = "/in/sp/resource/applicationContext.xml";
		ApplicationContext context = new ClassPathXmlApplicationContext(config);
		Student st = (Student) context.getBean("stu");
		st.display();
		Student st1 = (Student) context.getBean("stu1");
        st1.display();

	}
}
