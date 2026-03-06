package Day6;
class MyThread extends Thread{
        public  void run(){
            System.out.println("Thread is Running");
        }
    }
    public class NewState {
        static void main(String[]args){
            MyThread t1=new MyThread();
            System.out.println("State "+t1.getState());
        }
    }

