package homework8;

/** @author Nino Narimanidze */
public class MultiCatchDemo {

    public static void processInput(String input) {
        try {
            int result = Integer.parseInt(input);
            int[] arr = {10, 20};
            System.out.println("შედეგი: " + (arr[result] / result));
        } catch (NumberFormatException e) {
            System.out.println("არასწორი რიცხვი: " + input);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ინდექსი მასივის გარეთ: " + input);
        } catch (ArithmeticException e) {
            System.out.println("ნულზე გაყოფა");
        }
    }

    public static void main(String[] args) {
        processInput("1");
        processInput("abc");
        processInput("0");
        processInput("99");
    }
}
