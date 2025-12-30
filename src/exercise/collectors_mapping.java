package exercise;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class collectors_mapping {

    public static void main(String[] args) {
        List<Person> list = new ArrayList<>();
        list.add(new Person("Alice", 30));
        list.add(new Person("Boleys", 32));
        list.add(new Person("Roms", 23));
        list.add(new Person("AMcdowl", 30));
        List<String> result = list.stream().collect(Collectors.mapping(Person::getName, Collectors.toList()));
        System.out.println(result);

        String result2 = list.stream().map(Person::getName).collect(Collectors.joining(","));
        System.out.println(result2);

        String result3 = list.stream().map(Person::getName).map(String::toUpperCase).collect(Collectors.joining(","));
        System.out.println(result3);

        String result4 = list.stream().collect(Collectors.mapping(Person::getName,
                Collectors.mapping(s -> s.toUpperCase(), Collectors.joining(","))));
        System.out.println(result4);
    }
}
