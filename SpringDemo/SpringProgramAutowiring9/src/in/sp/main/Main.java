package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.sp.bean.Student;
import in.sp.resource.javaFile;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(javaFile.class);
		Student stu=(Student) context.getBean(Student.class);
		stu.display();
	}
}
