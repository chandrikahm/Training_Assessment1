package Module4;
public class GarbageDemo {

    // We replace finalize() with a simple method for demonstration
    public void showStatus() {
        System.out.println("Object is alive and well.");
    }

    public static void main(String[] args) {
        GarbageDemo obj = new GarbageDemo();

        obj.showStatus();

        // Nulling the reference makes the object eligible for GC
        obj = null;

        // Requesting Garbage Collection
        System.gc();

        System.out.println("GC has been requested.");
    }
}