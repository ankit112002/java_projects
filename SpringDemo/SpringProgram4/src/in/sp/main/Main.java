package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import in.sp.bean.Student;
import in.sp.resource.configJavaFile;

public class Main
{
	public static void main(String[] args) {

		ApplicationContext context=new AnnotationConfigApplicationContext(configJavaFile.class);
		Student st=(Student) context.getBean("student");
		st.display();
	}

}
