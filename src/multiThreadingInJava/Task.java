package multiThreadingInJava;

public class Task implements Runnable{
    @Override
    public void run() {
        //what ever task you want to do in parallelism
        System.out.println("rakesh with thread " + Thread.currentThread());
    }
}
