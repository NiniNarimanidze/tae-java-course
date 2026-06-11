package homework4;

public class SumOfDigits {
    public static void main(String[] args) {

        int birthYear = 1997;
        int num = birthYear;
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        System.out.println("დაბადების წლის ციფრების ჯამი: " + sum);


    }
}
