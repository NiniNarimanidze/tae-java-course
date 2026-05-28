/** @author Nino Narimanidze */

package homework4;


public class FizzBuzz {
    public static void main(String[] args){

        int age = 29;
        int num = age * 3;

        for (int i = 1; i <= num ; i++) {
            if (i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0){
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");

            } else {
                System.out.println(i);
            }

        }

    }
}
