package homework10;

import java.util.List;
import java.util.stream.Collectors;

/** @author Nino Narimanidze */
public class MapStream {
    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Beka", "Cita");

        List<String> upper = names.stream()
                .map(n -> n.toUpperCase())
                .collect(Collectors.toList());

        List<Integer> lengths = names.stream()
                .map(n -> n.length())
                .collect(Collectors.toList());

        System.out.println(upper);
        System.out.println(lengths);
    }
}
