package in.sp.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	private String name;
	private int id;

	@Autowired
	@Qualifier("createobj21")
	private Address add;
	
	@Autowired
	private Subject subjects;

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

////public Address getAdd() {
//	return add;
// }
//
//
//
//
//
//public void setAdd(Address add) {
//	this.add = add;
//}
//

	public Subject getSubjects() {
		return subjects;
	}

	public void setSubjects(Subject subjects) {
		this.subjects = subjects;
	}

	public void display() {
		System.out.println("Name:-" + name);
		System.out.println("id:-" + id);
		System.out.println("Address:-" + add);
		System.out.println("Subjects:-"+subjects);
	}

}
