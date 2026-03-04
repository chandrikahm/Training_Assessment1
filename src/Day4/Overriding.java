package Day4;
class Vehicle{
    void run(){
        System.out.println("Vehicle is Running");
    }
}
class Bus extends Vehicle {
    @Override
    void run(){
        System.out.println("Bus is running smoothly");
    }
}
public class Overriding {
    static void main(String[] args) {
        Vehicle b=new Bus();
        b.run();

    }
}
