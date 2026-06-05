/** @author Nino Narimanidze */

package homework6;

public class Student {

    private String name;
    private int[] grades;

    public Student(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }
    public double averageGrade() {
        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        return (double) sum / grades.length;
    }
    public String getStatus() {
        if (averageGrade() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
        public static void main(String[] args) {
            Student s = new Student("ნინო", new int[]{85, 92, 78});
            System.out.println(s.getStatus());
        }
}
