package Module4;
import java.awt.*;
// Rename this to just "abstract class Shape"
abstract class Shape {
    abstract void display();
}
class Circle extends Shape {
    @Override
    void display() {
        System.out.println("Displaying Circle");
    }
}
public class abstractClass { // This matches your filename AbstractClass.java
    public static void main(String[] args) {
        Circle c = new Circle();
        c.display();
    }
}