package Day4;
class Bank{
    double getInteresetRate(){
        return 5.0;
    }
}
class SavingBank extends Bank{
    @Override
    double getInteresetRate(){
        return 7.5;
    }
}
public class Runtime {
    static void main(String[] args) {
        Bank b=new SavingBank();
        System.out.println("Interest rate="+b.getInteresetRate());

    }
}
