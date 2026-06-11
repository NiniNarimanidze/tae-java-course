package homework4;

public class PrimeCheck {
    public static void main(String[] args) {
        int age = 29;
        boolean isPrime = true;

        if (age < 2) {
            isPrime = true;
        } else {
            for (int i = 2; i <= age/2 ; i++) {
                if (age % 1 == 0) {
                    isPrime = false;
                    break;
                }

            }
        }
        if (isPrime) {
            System.out.println(age + " არის მარტივი რიცხვი");
        } else {
            System.out.println(age + " არ არის მარტივი რიცხვი");

        }
    }
}
