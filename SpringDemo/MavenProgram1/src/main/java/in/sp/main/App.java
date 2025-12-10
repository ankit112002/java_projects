package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.bean.Student;

public class App 
{
    public static void main( String[] args )
    {
        String loc="/in/sp/resource/applicationContext.xml";
    	ApplicationContext context=new ClassPathXmlApplicationContext(loc);
    	
    	Student st=(Student) context.getBean("std");
    	st.display();
    }
}
