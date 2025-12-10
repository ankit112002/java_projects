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
	  Address ad=new Address();
	  ad.setHouseno(90);
	  ad.setCity("indore");
	  ad.setPincode(452016);
	  return ad;
  }
  @Bean
  public Student createobj2(){
	  Student st=new Student();
	  st.setName("ankit");
	  st.setId(12);
	  st.setAdd(createobj1());
	  return st;
  }
}
