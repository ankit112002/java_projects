package in.sp.bean;

public class Address 
{
 private String houseno;
 private String city;
 private int pincode;
 


 public Address(String houseno, String city, int pincode) {
	super();
	this.houseno = houseno;
	this.city = city;
	this.pincode = pincode;
}



@Override
	public String toString() {
		// TODO Auto-generated method stub
		return houseno+","+city+","+pincode;
	}
 
}
