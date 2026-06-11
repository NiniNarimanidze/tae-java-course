/** @author Nino Narimanidze */

package homework5;

public class Fibonacci {
    public static long fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        long prev = 0;
        long current = 1;

        for (int i = 2; i <= n; i++) {
            long next = prev + current;
            prev = current;
            current = next;

        }
        return current;
    }

    public static void main(String[] args) {
        int age = 29;

        System.out.println("fib " + age + " = " + fib(age));
    }
}