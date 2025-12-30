package exercise.grouping_counting;

import exercise.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupBySameAge {

    public static void main(String[] args) {
        List<Person> list = new ArrayList<>();
        list.add(new Person("Alice", 30));
        list.add(new Person("Boleys", 32));
        list.add(new Person("Roms", 23));
        list.add(new Person("AMcdowl", 30));

        Map<Integer, Long> map = list.stream()
                .collect(Collectors.groupingBy(Person::getAge, Collectors.counting()));

        System.out.println("Group by age====");
        map.forEach((integer, lng) -> {
            System.out.println("Age " + integer + " Person " + lng);
        });

        System.out.println("Group by Name====");
        Map<Character, List<Person>> map1 = list.stream().collect(Collectors.groupingBy(person -> {
            return person.getName().charAt(0);
        }));

        System.out.println(map1);
    }
}
