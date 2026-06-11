/** @author Nino Narimanidze */

package homework5;


public class DigitCounter {

    public static int countDigits(int n) {
        if (n == 0) {
            return 1;
        }
        n = Math.abs(n);

        int count = 0;
        while (n > 0) {
            n /= 10;
            count++;
        }
        return count;
    }
    public static void main(String[] args) {

        int birthYear = 1997;

        System.out.println("Digits in birth year " + birthYear + " = " + countDigits(birthYear));

    }

}
