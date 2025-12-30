package exercise.comparator_example;

import java.util.*;
import java.util.stream.Collectors;

public class MaxElementInList {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(24);
        list.add(64);
        list.add(74);
        list.add(34);

        Optional<Integer> result = list.stream().collect(Collectors.maxBy(Comparator.naturalOrder()));
        Optional<Integer> result2 = list.stream().max(Comparator.reverseOrder());
        System.out.println("Max item in list is: " + result.get());
        System.out.println("Min item in list is: " + result2.get());

        List<String> fruits = Arrays.asList("Apple", "Banana", "Oranges", "Alfanzo Mango");
        Optional<String> longestFruitName = fruits.stream().max(Comparator.comparing(String::length));
        System.out.println("longest Fruit Name is: " + longestFruitName.get());

        List<Product> products = Arrays.asList(
                new Product("A", 100, "normal"),
                new Product("A1", 1300, "normal"),
                new Product("B", 250, "mid"),
                new Product("B1", 1250, "mid"),
                new Product("C", 50, "expensive"),
                new Product("C1", 530, "expensive"));
        Optional<Product> maxPrice = products.stream().max(Comparator.comparing(Product::getPrice));
        System.out.println("Most costly product is: " + maxPrice.get().getPrice());

        Map<String, Product> mostCostlyCategorywise = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory,
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(Product::getPrice)),
                                Optional::get)));

        mostCostlyCategorywise.forEach((s, product) -> {
            System.out.println("Category: " + s + " Cost: " + product.getPrice());
        });

    }
}
