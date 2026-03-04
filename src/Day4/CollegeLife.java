package Day4;
import java.sql.SQLOutput;
class Person{
    String name;
    Person(String name) {
        this.name = name;
    }
    void walk(){
        System.out.println(name+"is walking");
    }
}
class Student extends Person {
    Student(String name){
        super(name);
    }
    void study(){
        System.out.println( name+"is studying");
    }
}
class Proffessor extends Person {
    Proffessor(String name){
        super(name);
    }
    void teach(){
        System.out.println( name+"is teaching");
    }
}
public class CollegeLife {
    static void main(String[] args) {
        Student s=new Student("Chandu");
        Proffessor p=new Proffessor("Nirmal Sir");
        s.walk();
        s.study();
        p.walk();
        p.teach();
    }
}
