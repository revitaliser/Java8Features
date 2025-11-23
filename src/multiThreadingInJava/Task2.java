package multiThreadingInJava;

public class Task2 extends Thread{
    @Override
    public void run() {
        System.out.println("rakesh " + Thread.currentThread());
    }
}
