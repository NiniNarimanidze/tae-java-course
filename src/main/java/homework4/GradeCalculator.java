package homework4;

public class GradeCalculator {
    public static void main(String[] args) {

        int birthMonth = 1;
        String grade;

        if (birthMonth == 12) {
            grade ="A";
        } else if ( birthMonth >= 9 ) {
            grade = "B";
        } else if (birthMonth >= 6) {
            grade = "C";

        } else if (birthMonth >= 3) {
            grade = "D";

        }else {
            grade = "F";
        }
        System.out.println("შეფასება: " + grade);
    }
}
