package exercise;

import java.util.Arrays;
import java.util.stream.Collectors;

public class FilterDoubleSum {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7,8,9,10};
        //Arrays.stream(arr).filter( n -> n%2 ==0).map(i -> i*2).forEach(System.out::print);
        int result = Arrays.stream(arr).filter(n -> n % 2 == 0)
                .map(i -> i * 2).sum();
        System.out.println("result " + result);
    }
}
