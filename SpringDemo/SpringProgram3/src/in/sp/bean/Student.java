package in.sp.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student 
{ 
	@Value("deeepa")
	private String name;
	@Value("12")
	private int id;
	@Value("93935745747")
	private String mob;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getMob() {
		return mob;
	}
	public void setMob(String mob) {
		this.mob = mob;
	}
	
	public void display() {
		System.out.println("Name:-"+name);
		System.out.println("Id:-"+id);
		System.out.println("Mob:-"+mob);
	}
	

}
