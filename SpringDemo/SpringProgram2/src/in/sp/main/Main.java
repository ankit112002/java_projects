package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.sp.bean.Student;
import in.sp.resoures.ConfigJavaFile;

public class Main 
{ 
 public static void main(String[] args) {
	
	
 ApplicationContext context = new AnnotationConfigApplicationContext(ConfigJavaFile.class);
  
 //Student st=(Student) context.getBean("std1");
 //st.display();
 //by method
 
 //Student st=(Student) context.getBean(Student.class);
 //st.display();
 //class
 
 Student st=(Student) context.getBean("std1");
 st.display();
 //object
 }
}
