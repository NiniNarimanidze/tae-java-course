
/** @author Nino Narimanidze */

package homework6;

public class Person {

    private String name;
    private int age;
    private String email;

    public Person(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email =email;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getEmail(){
        return email;
    }
    public void introduce(){
        System.out.println("გამარჯობა, მე ვარ " + name + " , " + age + " წლის.");
    }

    public static void main(String[] args) {
        Person me = new Person("ნინო ნარიმანიძე", 29, "Ninonarimanidze.111@gmail.com");
        Person friend = new Person("გვანცა", 28, "Gvantsa@gmail.com");

        me.introduce();
        friend.introduce();


        System.out.println(me.getName());

    }
}
