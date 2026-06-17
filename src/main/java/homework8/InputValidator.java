package homework8;

/** @author Nino Narimanidze */
public class InputValidator {

    public static int processAge(String input) throws NumberFormatException, IllegalArgumentException {
        int age = Integer.parseInt(input);
        if (age < 0) {
            throw new IllegalArgumentException("ასაკი უარყოფითია: " + age);
        }
        return age * 12;
    }

    public static void main(String[] args) {
        String[] inputs = {"25", "abc", "-5"};

        for (String input : inputs) {
            try {
                int months = processAge(input);
                System.out.println(" " + input + " >>> " + months + " თვე");
            } catch (NumberFormatException e) {
                System.out.println(" " + input + " >>> არ არის რიცხვი");
            } catch (IllegalArgumentException e) {
                System.out.println(" " + input + " >>> " + e.getMessage());
            }
        }
    }
}
