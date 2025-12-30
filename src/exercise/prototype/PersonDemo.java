package exercise.prototype;

import java.util.Arrays;

class Address {
	private String streetName;
	private int houseNumber;
	public Address(String streetName, int houseNumber) {
		super();
		this.streetName = streetName;
		this.houseNumber = houseNumber;
	}
	public Address(Address other) {
		this.streetName = new String(other.streetName);
		this.houseNumber = other.houseNumber;
	}
	
	public String getStreetName() {
		return streetName;
	}
	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}
	public int getHouseNumber() {
		return houseNumber;
	}
	public void setHouseNumber(int houseNumber) {
		this.houseNumber = houseNumber;
	}
	@Override
	public String toString() {
		return "Address [streetName=" + streetName + ", houseNumber=" + houseNumber + "]";
	}
	
}

class Person {
	private String[] name;
	private Address address;
	public Person(String[] name, Address address) {
		super();
		this.name = name;
		this.address = address;
	}
	public Person(Person other) {
		this.name = other.name.clone();
		this.address = new Address(other.address);
	}
	
	public String[] getName() {
		return name;
	}
	public void setName(String[] name) {
		this.name = name;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Person [name=" + Arrays.toString(name) + ", address=" + address + "]";
	}
	
}
public class PersonDemo {

	public static void main(String[] args) {
		Person amit = new Person(new String[] {"Amit", "Gupta"}, 
				new Address("Gyankhand", 101));		
		Person udit = new Person(amit);
		udit.getAddress().setHouseNumber(102);
		udit.setName(new String[] {"Udit","Gupta"});
		System.out.println(amit);		
		System.out.println(udit);
	}
}
