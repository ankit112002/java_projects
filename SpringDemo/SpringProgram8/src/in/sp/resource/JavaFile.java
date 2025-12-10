package in.sp.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;

@Configuration
public class JavaFile 
{
  @Bean	
  public Address createobj1() {
	  Address ad=new Address(90,"indore",452016);
	  
	  return ad;
  }
  @Bean
  public Student createobj2(){
	  Student st=new Student("ankit",12,createobj1());
	  
	  return st;
  }
}
