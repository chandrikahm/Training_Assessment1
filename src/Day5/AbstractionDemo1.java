package Day5;
abstract class Appliance{
    //abstract method(Without method body)
    abstract void turnOn();
    //Non abstact(wWith body)
    void plugIn(){
        System.out.println("Appliance is plugg");
    }
}
class Fan extends Appliance{
    @Override
    void turnOn() {
        System.out.println("Fan is spinning");
    }
}
public class AbstractionDemo1 {
    static void main(String[] args) {
        Appliance a=new Fan();
        a.plugIn();
        a.turnOn();
    }
}
