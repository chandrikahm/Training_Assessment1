package Day5;
class BreakingBad{
    void run(){
        System.out.println("Running");
    }
}
class walterwhite extends BreakingBad{
    @Override
    void run(){
        System.out.println("Walterwhite");
    }
}
public class FinalDestination {
    static void main(String[] args) {
        final int MAX=100;
        System.out.println("Max value:"+MAX);
        BreakingBad w=new walterwhite();
        w.run();
    }
}
