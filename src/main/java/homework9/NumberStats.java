package homework9;

import java.util.ArrayList;
import java.util.List;

/** @author Nino Narimanidze */
public class NumberStats {

    public static int findMax(List<Integer> list) {
        int max = list.get(0);
        for (int n : list) {
            if (n > max) {
                max = n;
            }
        }
        return max;
    }

    public static int findMin(List<Integer> list) {
        int min = list.get(0);
        for (int n : list) {
            if (n < min) {
                min = n;
            }
        }
        return min;
    }

    public static double average(List<Integer> list) {
        int sum = 0;
        for (int n : list) {
            sum += n;
        }
        return (double) sum / list.size();
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(45);
        numbers.add(82);
        numbers.add(13);
        numbers.add(67);
        numbers.add(29);

        System.out.println("Max: " + findMax(numbers));
        System.out.println("Min: " + findMin(numbers));
        System.out.println("Average: " + average(numbers));
    }
}
