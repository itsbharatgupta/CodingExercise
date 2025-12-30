package exercise.builder;

import exercise.builder.Employee.EmployeeBuilder;

public class BuilderPatternExampleMain {

	public static void main(String[] args) {
		BuilderPatternExample car = new BuilderPatternExample.
		BuilderPatternExampleBuilder("Santro", "Hundayi", "RJ-05-1221")
		.setAirbag(false).setMusic(true).build();
		
		System.out.println("made= " + car.getMade());
		System.out.println("model= " + car.getModel());
		System.out.println("RegistrationNumber= " + car.getRegistrationNumber());
		System.out.println("is Airbag= " + car.isAirbag());
		System.out.println("is Music= " + car.isMusic());
		
		Employee emp = new Employee.EmployeeBuilder("Bharat", 252080)
				.setEmail("bharat@gmail.com")
				.build();
		System.out.println("Employee Name= " + emp.getName());
		System.out.println("Employee ID= " + emp.getEmployeeId());
		System.out.println("Employee Address= " + emp.getAddress());
		System.out.println("Employee Email= " + emp.getEmail());
	}
}
