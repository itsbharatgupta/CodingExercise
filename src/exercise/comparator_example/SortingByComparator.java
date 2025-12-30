package exercise.comparator_example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import exercise.Person;

public class SortingByComparator {

	public static void main(String[] args) {
		List<Person> list = new ArrayList<>();
		list.add(new Person("Ramesh", 39));
		list.add(new Person("Mamesh", 35));
		list.add(new Person("Suesh", 31));
		list.add(new Person("Hemanth", 23));
		list.add(new Person("Amanth", 24));
		list.sort(Comparator.comparing(Person::getName));
		list.forEach(System.out::println);
	}
}
