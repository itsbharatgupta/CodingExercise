package exercise.grouping_counting;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurenceOfEachLetter {

	public static void main(String[] args) {
		String s = "This is the sample string";
		List<Character> list = new ArrayList<>();
		for (int i=0; i<s.length(); i++) {
			list.add(s.charAt(i));
		}
		Map<Character, Long> result = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		result.forEach((k,v) -> {
			System.out.print(k);
			System.out.println(v);
		});
	}
}
