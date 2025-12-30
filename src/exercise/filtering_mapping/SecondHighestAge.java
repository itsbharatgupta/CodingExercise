package exercise.filtering_mapping;

import exercise.Person;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SecondHighestAge {

    public static void main(String[] args) {
        Person p1 = new Person("Shyam", 32);
        Person p2 = new Person("Ram", 42);
        Person p3 = new Person("Kanha", 12);
        Person p4 = new Person("rama", 02);

        List<Person> persons = Arrays.asList(p1,p2,p3,p4);
        Optional<Person> person = persons.stream()
                .sorted(Comparator.comparing(Person::getAge).reversed())
                .skip(1)
                .findFirst();
        person.map(Person::getName).ifPresent(System.out::println);
    }
}
