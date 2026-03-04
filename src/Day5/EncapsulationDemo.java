package Day5;
class Student{
    private String name;
    private int age;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }

    public int getAge() {
        return age;
    }
}
public class EncapsulationDemo {
    static void main(String[] args) {
        Student s=new Student();
        s.setName("Chandrika");
        s.setAge(21);
        System.out.println("Name :"+s.getName());
        System.out.println("Age:"+s.getAge());

    }
}
