package exercise.deepclone;

import java.util.Arrays;

class Address implements Cloneable{

	private String streetName;
	private int houseNumber;

	public Address(String streetName, int houseNumber) {
		super();
		this.streetName = streetName;
		this.houseNumber = houseNumber;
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

	@Override
	public Object clone() throws CloneNotSupportedException {
		return new Address(streetName, houseNumber);
	}

	
}
public class Person {

	private String[] name;
	private Address address;
	public Person(String[] name, Address address) {
		super();
		this.name = name;
		this.address = address;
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
	@Override
	public Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return new Person(name.clone(), (Address)address.clone());
	}

	public static void main(String[] args) throws CloneNotSupportedException {
		Person amit = new Person(new String[]{"Amit","Gupta"}, new Address("Gyankkhand", 101));
		System.out.println("Amit: " + amit);
		Person udit = (Person)amit.clone();
		udit.name = new String[] {"Udit", "Gupta"};
		udit.address.setHouseNumber(102);
		System.out.println("Udit: " + udit);
	}
}
