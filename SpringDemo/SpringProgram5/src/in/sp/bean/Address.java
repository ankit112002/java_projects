package in.sp.bean;

public class Address 
{
 private String houseno;
 private String city;
 private int pincode;
 

public void setHouseno(String houseno) {
	this.houseno = houseno;
}
public void setCity(String city) {
	this.city = city;
}
public void setPincode(int pincode) {
	this.pincode = pincode;
}
 @Override
	public String toString() {
		// TODO Auto-generated method stub
		return houseno+","+city+","+pincode;
	}
 
}
