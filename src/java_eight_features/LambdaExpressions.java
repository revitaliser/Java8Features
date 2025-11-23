package java_eight_features;

import java.util.ArrayList;
import java.util.List;

public class LambdaExpressions {

    public static void main(String[] args) {


        FunctionalInterface functionalInterface = (a) -> System.out.println(2 * a);
        functionalInterface.abstractFunction(8);

        FunctionalInterface2 functionalInterface2 = (b, c) -> System.out.println(b +" "+ c);
        functionalInterface2.printData(4, 5);


        FunctionalInterfaceForMathematicalCalc add
                = (x, y) -> x + y;
        FunctionalInterfaceForMathematicalCalc multiply = (x, y) -> x * y;

        EvenOrOddChecking check = (x, y) -> x % y == 0;

        if (check.test(4, 2)) {
            System.out.println("4 is an even number");
        }
        if (!check.test(7, 2)) {
            System.out.println("7 is not even number");
        }

        System.out.println("this is addition method" + " " + add.calculator(4,5));
        System.out.println("this is multiplication method" + " " + multiply.calculator(4, 6));

        List<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(6);
        list.add(7);
        list.add(9);
        list.add(10);
        list.add(12);

        list.forEach(number -> {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        });



    }

}
