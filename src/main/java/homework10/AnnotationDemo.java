package homework10;

import java.lang.reflect.Method;

/** @author Nino Narimanidze */
public class AnnotationDemo {

    @AuthorAnnotation(name = "Nino Narimanidze", date = "2026-06-19")
    public void firstMethod() {
        System.out.println("First method");
    }

    @AuthorAnnotation(name = "Anna")
    public void secondMethod() {
        System.out.println("Second method");
    }

    public static void main(String[] args) {
        for (Method method : AnnotationDemo.class.getDeclaredMethods()) {
            AuthorAnnotation author = method.getAnnotation(AuthorAnnotation.class);
            if (author != null) {
                System.out.println(method.getName() + " by " + author.name() + " (" + author.date() + ")");
            }
        }
    }
}