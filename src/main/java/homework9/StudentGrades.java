package homework9;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** @author Nino Narimanidze */
public class StudentGrades {

    static Map<String, List<Integer>> students = new HashMap<>();

    public static double averageFor(String name) {
        List<Integer> grades = students.get(name);
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    public static void main(String[] args) {
        students.put("Anna", Arrays.asList(85, 92, 78, 90));
        students.put("Beka", Arrays.asList(70, 65, 80, 75));
        students.put("Cika", Arrays.asList(95, 98, 92, 100));

        for (String name : students.keySet()) {
            System.out.println(name + ": " + students.get(name) + " avg=" + averageFor(name));        }
    }
}
