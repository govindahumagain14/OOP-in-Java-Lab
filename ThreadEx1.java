//Lab 11 - Q2) Java Program To Create a Thread By Using/Implementing Runnable interface.
//Create Threads - By implementing Runnable Interface 
class MyThread implements Runnable{
    // initiated run method for Thread - Method to start Thread
    public void run(){
        String str = "MyThread Thread Started Running!!!....";
        System.out.println(str);
    }
}
public class ThreadEx1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        // initializing Thread Object
        Thread obj = new Thread(t1); //Thread obj = new Thread(new MyThread());
        // Running Thread
        obj.start();
    }
}
