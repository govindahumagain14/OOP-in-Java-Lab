// Creating and running  threads using sub classing Thread
/* Creating three threads using the class Thread and then running them concurrently. */
class ThreadA extends Thread{
    public void run() {
        System.out.println("ThreadA Running!!!...");
    }
}

class ThreadB extends Thread {
    public void run() {
        System.out.println("ThreadB Running!!!...");  
	}
}
class ThreadC extends Thread{
    public void run() {
        System.out.println("ThreadC Running!!!...");
    }
}
public class ThreadExample1 {
    public static void main(String args[]) {
        ThreadA a = new ThreadA();
        ThreadB b = new ThreadB();
        ThreadC c = new ThreadC();
        a.start();
        b.start();
        c.start();
        System.out.println("... Multithreading is over ");
    }
}
