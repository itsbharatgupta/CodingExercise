package exercise.partitioningBy;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddPartition {

    //Given a list of integers, partition them into two lists: one containing even numbers and the other containing odd numbers.
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(3, 8, 12, 5, 10, 7, 6);

        // Partition numbers into even and odd lists
        Map<Boolean, List<Integer>> evenOddPartitionMap = numbers.stream().
                collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println("Odd numbers = " + evenOddPartitionMap.get(false));
        System.out.println("Even numbers = " + evenOddPartitionMap.get(true));
    }
}
