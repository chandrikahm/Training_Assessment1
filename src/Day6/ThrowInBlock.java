package Day6;
public class ThrowInBlock {
    static void main(String[]args){
        try{
            System.out.println("Inside Try Block");
            throw new ArithmeticException("Exeception from try");
        }
        catch(ArithmeticException e){
            System.out.println("Exception Caught"+e.getMessage());
            throw new NullPointerException("Exception from catch");
        }
        finally{
            System.out.println("Inside finally block");
            throw new IllegalStateException("Exeception from file block");
        }
    }
}

