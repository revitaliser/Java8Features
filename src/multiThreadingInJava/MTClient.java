package multiThreadingInJava;

import java.util.Arrays;
import java.util.List;

public class MTClient {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList
                (1, 2, 3);
        list.stream().forEach(item ->  {
                    MTFactorial mtFactorial = new MTFactorial(item);
                    Thread thread = new Thread(mtFactorial);
                    thread.start();
                });
    }
}
