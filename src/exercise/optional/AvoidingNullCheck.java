package exercise.optional;

import exercise.Person;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AvoidingNullCheck {
    public static void main(String[] args) {
        Person p = new Person("Sachin", 45);
        Person p2 = new Person(null, 1);

        List<Person> persons = Arrays.asList(p,p2);
        persons.stream().map(Optional::ofNullable)
                .forEach(optionalPerson -> optionalPerson.map(Person::getName).ifPresent(System.out::println));

        String name = "Alice";
        String nullName = null;

        Optional<String> opt = Optional.of(name);         // ✅ Works fine
//        Optional<String> opt2 = Optional.of(nullName);    // ❌ Throws NullPointerException
        Optional<String> opt3 = Optional.ofNullable(name);      // Optional["Alice"]
        Optional<String> opt4 = Optional.ofNullable(nullName);  // Optional.empty
        opt4.ifPresent(String::toUpperCase);
        opt4.map(String::toUpperCase).ifPresent(System.out::println);
        System.out.println(opt4.orElse("UNKNOWN"));
        System.out.println(opt4.orElseGet(() -> {return "";}));
        System.out.println(opt4.orElseThrow(() -> {throw new RuntimeException("test");}));
    }
}
