package in.sp.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcDaoSupport;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class javaFile
{
 @Bean
 public DriverManagerDataSource myDataSource() {
	 DriverManagerDataSource data=new DriverManagerDataSource();
	 data.setDriverClassName("com.mysql.cj.jdbc.Driver");
	 data.setUrl("jdbc:mysql://localhost:3306/spring_jdbc_db");
	 data.setUsername("root");
	 data.setPassword("Ma@8878415545");
	 return data;
 }
 @Bean
 public NamedParameterJdbcTemplate myNamed() {
	 NamedParameterJdbcTemplate tt=new NamedParameterJdbcTemplate(myDataSource());
	 return tt;
	 
 }
}
