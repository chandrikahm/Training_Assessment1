package Day5;
interface Animal{
    void sound();
    default void bite(){
        System.out.println("Animals Bites");
    }
}
class cat implements Animal{
    @Override
    public void sound() {
        System.out.println("Meow Meow");
    }
}
public class InterfaceDemo {
    static void main(String[] args) {
        cat c=new cat();
        c.sound();
        c.bite();
    }
}
