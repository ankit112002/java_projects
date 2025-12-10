package in.sp.bean;

public class Student {
	private String name;
	private int id;
	private String city;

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

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
	
	public void display() {
		System.out.println("Name:-"+name);
		System.out.println("ID:-"+id);
		System.out.println("City:-"+city);
	}

}
