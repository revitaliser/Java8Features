package multiThreadingInJava;

public class Client {
    public static void main(String[] args) {
        System.out.println("I aam going to know about threading");
        Task task = new Task();
        Thread thread = new Thread(task);
        Thread thread5 = new Thread(task);
        thread.start();
        thread5.start();

        Thread thread1 = new Task2();
        Thread thread2 = new Task2();
        Thread thread3 = new Task2();
        thread1.start();
    }
    //main is default thread, created at the time of starting of execution
    //Daemon, user thread
    // Main is also user thread
    //Daemon threads are running in the background
    //2 separate instances
    //every instance you have separate main thread
    // main thread is getting created from main method
}
