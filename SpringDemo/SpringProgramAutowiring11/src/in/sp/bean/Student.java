package in.sp.bean;

public class Student {
	private String name;
	private int id;
	private Address add;

	

	public Student(String name, int id, Address add) {
		super();
		this.name = name;
		this.id = id;
		this.add = add;
	}



	public void display() {
		System.out.println("Name:-" + name);
		System.out.println("id:-" + id);
		System.out.println("Address:-" + add);
	}

}
