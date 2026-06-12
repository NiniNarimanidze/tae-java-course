/** @author Nino Narimanidze */
package homework7;

public class Square implements Drawable {

    @Override
    public void draw() {
        System.out.println("Drawing Square");
    }

    public static void main(String[] args) {
        Drawable[] drawings = {
                new Square(),
                new Triangle(),
                new Star()
        };

        for (Drawable drawing : drawings) {
            drawing.draw();
        }
    }
}
