package homework10;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** @author Nino Narimanidze */
public class GroupByLength {
    public static void main(String[] args) {
        List<String> words = List.of("a", "bb", "cc", "ddd", "ee", "fff");

        Map<Integer, List<String>> byLength = words.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(byLength);
    }
}
