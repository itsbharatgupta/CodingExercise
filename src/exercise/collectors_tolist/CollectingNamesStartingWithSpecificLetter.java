package exercise.collectors_tolist;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectingNamesStartingWithSpecificLetter {
    /*
    Exercise 2: Counting Occurrences of Words by Length
    Scenario: Given a list of words, group them by their length and count the occurrences of words for each length.
     */

    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "orange", "grape", "kiwi", "pear");

// Group words by their length and count occurrences
        Map<Integer, Long> wordCountByLength = words.stream()
                        .collect(Collectors.groupingBy(String::length, Collectors.counting()));
        System.out.println("Word count by length: " + wordCountByLength);
    }


}
