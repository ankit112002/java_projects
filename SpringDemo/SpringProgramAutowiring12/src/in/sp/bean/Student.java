package in.sp.bean;

public class Student {
	private String name;
	private int id;
	private Address add;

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

	public Address getAdd() {
		return add;
	}

	public void setAdd(Address add) {
		this.add = add;
	}

	public void display() {
		System.out.println("Name:-" + name);
		System.out.println("id:-" + id);
		System.out.println("Address:-" + add);
	}

}
