package multiThreadingInJava;

import java.util.Arrays;
import java.util.List;

public class FactorialDemo {
    public static void main(String[] args) {
        Long startTime = System.currentTimeMillis();
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
        list.stream().parallel().map(item -> getFactorial(item)).forEach(item ->
                System.out.println("Factorial of the given num is doe by thread " +
                        Thread.currentThread().getName() + "the value is " + item));
        Long endTime = System.currentTimeMillis();
        System.out.println("I am in main" + (endTime - startTime));
    }

    public static int getFactorial(int num) {
        int output = 1;
        for (int i = 2; i <= num; i++) {
            output = output * i;
        }
        return output;
    }
}

//main: 10 sec

