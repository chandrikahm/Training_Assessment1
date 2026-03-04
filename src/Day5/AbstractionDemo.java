package Day5;
abstract class Shape{
    abstract void draw();//Abstract method without a method body
    void area(){//Non abstract method
        System.out.println("Area of a Shape");
    }
}
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}
    public class AbstractionDemo {
    static void main(String[] args) {
        Shape s=new Circle();
        s.draw();
        s.area();
    }
}
