package exercise.filtering_mapping;

import java.util.Arrays;
import java.util.List;

public class StreamExercise1 {
    public static void main(String[] args) {
        List<String> mixedList = Arrays.asList("Java", "8", "Streams", "API", "10", "Programming", "5");

        int sumOfSquares = mixedList.stream()
                .filter(s -> s.matches("\\d+")) // Filter out strings representing numbers
                .mapToInt(Integer::parseInt)     // Convert strings to integers
                .map(n -> n * n)                 // Square each integer
                .sum();                          // Calculate the sum

        System.out.println("Sum of squares of numbers in the list: " + sumOfSquares);
    }
}
