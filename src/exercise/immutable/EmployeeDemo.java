package exercise.immutable;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDemo {

	public static void main(String[] args) {
		List<String> phones = new ArrayList<>();
		phones.add("+91-8877559988");
		EmployeeImmutible obj = new EmployeeImmutible("Rajashekhar", 2301, phones, new Address("Super Market", 101));
		System.out.println("Emp: = " + obj);

	}

}
