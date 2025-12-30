import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String[] args) {
        String s = "I have 3 orange and 2 bananas";

        int sum = Arrays.stream(s.split("")).filter(str -> str.matches("[0-9]"))
                .mapToInt(s1 -> Integer.parseInt(s1)).sum();
        System.out.println(sum);

        List<Character> list = new ArrayList<>(s.length());
        for(int i=0; i<s.length();i++){
            list.add(s.charAt(i));
        }
        Map<Character, Long> result = list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        result.forEach((k,v) -> {
            System.out.println(k + " : " + v);
        });

        User user = new User("Amit", 80);
        User user1 = new User("Rachit", 20);
        User user2 = new User("Sumit", 90);
        User user3 = new User("Kavit", 10);
        
        List<User> users = new ArrayList<>();
        users.add(user);
        users.add(user1);
        users.add(user2);
        users.add(user3);

        OptionalDouble result2 = users.stream().filter(u -> {
            return u.getScore() < 75;
        }).mapToInt(User::getScore).average();
        System.out.println(result2);

        List<Integer> numList = Arrays.asList(1,2,3);
        Integer summer = numList.stream().reduce(4, (accumulator, element) -> {
            return accumulator = accumulator + element;
        });
        System.out.println(summer);

//        ----------------

        List<Team> teamList = new ArrayList<>();
        Team team = new Team("Kopin", 80);
        Team team1 = new Team("Kopin", 50);
        Team team2 = new Team("Kopin", 90);
        Team team3 = new Team("Inter", 30);
        Team team4 = new Team("Inter", 80);
        Team team5 = new Team("Inter", 10);
        Team team6 = new Team("Sun", 20);
        Team team7 = new Team("Sun", 30);

        teamList.add(team);
        teamList.add(team1);
        teamList.add(team2);
        teamList.add(team3);
        teamList.add(team4);
        teamList.add(team5);
        teamList.add(team6);
        teamList.add(team7);
        System.out.println("Max score: " + teamList.stream().mapToInt(Team::getScore).max().getAsInt());


        /**
         * import java.util.Comparator;
         * import java.util.List;
         * import java.util.Map;
         * import java.util.Optional;
         * import java.util.stream.Collectors;
         *
         * public class StreamChallenge {
         *
         *     public Map<String, User> findTopUserPerTeam(List<User> users) {
         *
         *         // Use Comparator.comparing to sort by score in descending order
         *         Comparator<User> scoreComparator = Comparator.comparing(User::getScore);
         *
         *         Map<String, User> topUsers = users.stream()
         *             // 1. Group by the Team name (The Map Key)
         *             .collect(Collectors.groupingBy(
         *                 User::getTeam,
         *
         *                 // 2. Downstream Collector: Find the user with the max score
         *                 Collectors.collectingAndThen(
         *                     // Inner Collector: Find the max User based on score
         *                     Collectors.maxBy(scoreComparator),
         *
         *                     // Final Function: Unwrap the Optional<User>
         *                     // We can safely use .get() here because groupingBy
         *                     // ensures that the Optional will be present if the key was created.
         *                     Optional::get
         *                 )
         *             ));
         *
         *         return topUsers;
         *     }
         * }
         */
    }
}
