package snippet;

public class Snippet {
	<?xml version="1.0" encoding="UTF-8"?>
	<beans xmlns="http://www.springframework.org/schema/beans"
		xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
		xsi:schemaLocation="
	        http://www.springframework.org/schema/beans http://www.springframework.org/schema/beans/spring-beans.xsd">
	
		<bean class="in.sp.beans.Student" id="stu">
			<property name="name" value="Ankit"></property>
			<property name="id" value="101"></property>
			<property name="email" value="ankit@123"></property>
		</bean>
		
		<bean class="in.sp.beans.Student" id="stu1">
			<property name="name" value="Ansh"></property>
			<property name="id" value="102"></property>
			<property name="email" value="ansh@123"></property>
		</bean>
	
	</beans>
	
}

