/** @author Nino Narimanidze */

package homework4;

public class EvenOddCounter {
    public static void main(String[] args) {
        int birthYear = 1997;
        int lastTwoNum = birthYear % 100;
        int even = 0;
        int odd = 0;

        for (int i = 1; i <= lastTwoNum ; i++) {
            if (i % 2 == 0){
                even ++;
            }else {
                odd ++;
            }

        }
        System.out.println("ლუწი: " + even);
        System.out.println("კენტი: " + odd);

    }
}

