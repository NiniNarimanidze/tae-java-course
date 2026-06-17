package homework8;

/** @author Nino Narimanidze */
public class AgeValidator {

    public void validate(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("ასაკი არ შეიძლება იყოს უარყოფითი: " + age);
        }
        if (age > 150) {
            throw new InvalidAgeException("ასაკი არ შეიძლება იყოს 150-ზე მეტი: " + age);
        }
    }

    public static void main(String[] args) {
        AgeValidator validator = new AgeValidator();

        int[] testAges = {25, -5, 200};

        for (int age : testAges) {
            try {
                validator.validate(age);
                System.out.println("ასაკი " + age + " ვალიდურია");
            } catch (InvalidAgeException e) {
                System.out.println("შეცდომა: " + e.getMessage());
            }
        }
    }
}