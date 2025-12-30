package exercise.optional;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class RemoveNull {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("apple", "banana", null, "orange", null);
        List<String> upeercaseList = list.stream().filter(s -> Objects.nonNull(s))
                .map(s -> s.toUpperCase()).collect(Collectors.toList());
        System.out.print(upeercaseList);

    }
}
