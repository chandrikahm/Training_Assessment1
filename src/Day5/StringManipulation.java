package Day5;
public class StringManipulation {
    static void main(String[] args) {
        String st1="Rocky";
        String st2="Rocky";
        String st3="Adheere";
        //Using equals()
        System.out.println(st1.equals(st2));
        System.out.println(st1.equals(st3));

        //Using CompareTo
        System.out.println(st1.compareTo(st2));
        System.out.println(st1.compareTo(st3));
        System.out.println(st3.compareTo(st1));

        //lexicograpic
    }
}
