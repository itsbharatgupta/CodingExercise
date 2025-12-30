package exercise.grouping_counting;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByFirstLetter {
	public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Anna", "David", "Eva", "Andrew", "Alex");

        Map<Character, Long> countByFirstLetter = names.stream()
                .collect(Collectors.groupingBy(
                        name -> name.charAt(0),    // Group names by their first letter
                        Collectors.counting()     // Count occurrences of names for each letter
                ));

        System.out.println("Count of names by first letter: " + countByFirstLetter);
    }
}
