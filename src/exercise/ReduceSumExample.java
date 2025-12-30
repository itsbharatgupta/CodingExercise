package exercise;

import java.util.Arrays;
import java.util.stream.IntStream;

public class ReduceSumExample {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4};
        int result = Arrays.stream(arr).reduce(1, (accumulator,element) -> {
                    return accumulator = accumulator * element;
                });
        System.out.println("result " + result);

        int totalSum = IntStream.range(1, 9).reduce(0, Integer::sum);
        System.out.println("totalSum " + totalSum);

    }
}
