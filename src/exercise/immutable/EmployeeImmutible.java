package exercise.immutable;

import java.util.Collections;
import java.util.List;

final class Address implements Cloneable{
	final private String streetName;
	final private int houseNumber;

	public Address(String streetName, int houseNumber) {
		super();
		this.streetName = streetName;
		this.houseNumber = houseNumber;
	}

	public String getStreetName() {
		return streetName;
	}

	public int getHouseNumber() {
		return houseNumber;
	}

	@Override
	public String toString() {
		return "Address [streetName=" + streetName + ", houseNumber=" + houseNumber + "]";
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		return new Address(this.streetName, this.houseNumber);
	}
}

final public class EmployeeImmutible {

	final private String name;
	final private int empId;
	final private List<String> phones;
	final private Address address;

	public EmployeeImmutible(String name, int empId, List<String> phones, Address address) {
		super();
		this.name = name;
		this.empId = empId;
		this.phones = phones;
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public int getEmpId() {
		return empId;
	}

	public List<String> getPhones() {
		return Collections.unmodifiableList(phones); // if we have collection then return Collections.unmodifiableList
	}

	public Address getAddress() throws CloneNotSupportedException {
		return (Address)address.clone(); // deep cloninig to address mutable class in imuttable
	}

	@Override
	public String toString() {
		return "EmployeeImmutible [name=" + name + ", empId=" + empId + ", phones=" + phones + ", address=" + address
				+ "]";
	}
		
}
