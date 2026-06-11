/** @author Nino Narimanidze */

package homework4;

import javax.xml.namespace.QName;

public class PatternPrinter {
    public static void main(String[] args) {
        String Name ="Nino";
        int height = Name.length();

        for (int i = 1; i <= height ; i++) {
            for (int j = 1; j <= i ; j++) {
                System.out.print("*");

            }
            System.out.println();

        }


    }
}

