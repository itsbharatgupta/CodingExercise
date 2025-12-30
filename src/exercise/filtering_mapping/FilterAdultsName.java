package exercise.filtering_mapping;

import exercise.Person;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterAdultsName {

    public static void main(String[] args) {
        Person p1 = new Person("Shyam", 32);
        Person p2 = new Person("Ram", 42);
        Person p3 = new Person("Kanha", 12);
        Person p4 = new Person("rama", 02);

        List<Person> persons = Arrays.asList(p1,p2,p3,p4);
        List<String> adultNames = persons.stream()
                .filter(person -> person.getAge() > 18).map(Person::getName).collect(Collectors.toList());
        System.out.print(adultNames);
    }
}
