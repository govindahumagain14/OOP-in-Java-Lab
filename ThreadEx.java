//Lab 11 - Q1) Java Program To Create a Thread By Extending Thread class.
//Create Threads - By Extending Thread Class 
class MyThread extends Thread{
    // initiated run method for Thread - Method to start Thread
    public void run(){
        String str = "MyThread Thread Started Running!!!....";
        System.out.println(str);
    }
}
public class ThreadEx {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        // Running Thread
        t1.start();
    }
}
