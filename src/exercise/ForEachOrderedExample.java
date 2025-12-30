package exercise;

import java.util.Arrays;
import java.util.List;

public class ForEachOrderedExample {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // forEachOrdered() - Example of ordered processing
        numbers.stream()
                .parallel() // Use parallel stream
                .forEachOrdered(System.out::println); // Prints elements in original order

        Integer output = numbers.stream().parallel().reduce(5, (accumulator, element) -> {
            return (accumulator + element);
        });
        System.out.println("parallel stream output = " + output);
        output = numbers.stream().reduce(5, (accumulator, element) -> {
            return (accumulator + element);
        });
        System.out.println("sequential stream output = " + output);

        //But since the reduce operation is handled in parallel,
        // the number five actually gets added up in every worker thread:
        //https://www.baeldung.com/java-when-to-use-parallel-stream

    }
}
