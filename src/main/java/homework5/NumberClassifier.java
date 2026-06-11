/** @author Nino Narimanidze */
package homework5;

public class NumberClassifier {

    public static String classify(int n) {
        if (n > 0) {
            return "Positive";
        } else if (n < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    public static String classify(double n) {
        String sign;
        if (n > 0) {
            sign = "Positive";
        } else if (n < 0) {
            sign = "Negative";
        } else {
            sign = "Zero";
        }

        String type;
        if (n == Math.floor(n)) {
            type = "Whole double";
        } else {
            type = "Decimal";
        }

        return sign + " · " + type;
    }

    public static void main(String[] args) {

        System.out.println("classify(-5)    = " + classify(-5));
        System.out.println("classify(10)    = " + classify(10));
        System.out.println("classify(0)     = " + classify(0));


        System.out.println("classify(3.14)  = " + classify(3.14));
        System.out.println("classify(7.0)   = " + classify(7.0));
        System.out.println("classify(-2.5)  = " + classify(-2.5));

    }
}

