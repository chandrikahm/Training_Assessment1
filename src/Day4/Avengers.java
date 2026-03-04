package Day4;

public class Avengers {
    String Name;
    Avengers(String Name){
        this.Name=Name;
    }
    Avengers(){
        System.out.println("Default constructor called");
    }
    void display()
    {
        System.out.println("Tony Stark:"+Name);
    }
    public static void main(String[] args) {

    }
    }

