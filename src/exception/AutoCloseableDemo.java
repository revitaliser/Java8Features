package exception;

import java.io.Closeable;
import java.io.IOException;

public class AutoCloseableDemo implements Closeable {
    @Override
    public void close() throws IOException {
        System.out.println("I am in close method");
    }

    public void printData() {
        System.out.println("printing lines");
    }

    public static void main(String[] args) throws IOException {

        try(AutoCloseableDemo autoCloseableDemo = new AutoCloseableDemo()) {
                 autoCloseableDemo.printData();
        } catch (Exception e) {
            e.printStackTrace();
        }

        AutoCloseableDemo autoCloseableDemo = new AutoCloseableDemo();
//        try {
//            autoCloseableDemo.printData();
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            autoCloseableDemo.close();
//        }
    }
}
