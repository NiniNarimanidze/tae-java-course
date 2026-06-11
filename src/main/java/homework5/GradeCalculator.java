/** @author Nino Narimanidze */

package homework5;


public class GradeCalculator {


    public static String getGrade(int score) {
        if (score < 0 || score > 100) {
            return "Invalid";
        }

        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";

        } else if (score >= 70) {
            return "C";

        } else if (score >= 60) {
            return "D";

        } else {

            return "F";
        }

    }
    public static void main(String[] args) {
        int myScore =92;
        System.out.println("My score is " + (getGrade(myScore)));

        System.out.println(getGrade(45));
        System.out.println(getGrade(-5));
        System.out.println(getGrade(81));
    }


}
