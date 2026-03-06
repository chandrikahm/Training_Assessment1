package Module5;
public class ThreadLifeCycle extends Thread {

    public void run() {
        System.out.println("Thread Running");
    }

    public static void main(String[] args) {

        ThreadLifeCycle t = new ThreadLifeCycle();

        System.out.println(t.getState());

        t.start();

        System.out.println(t.getState());
    }
}
