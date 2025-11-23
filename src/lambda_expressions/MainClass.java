package lambda_expressions;

public class MainClass {
    public static void main(String[] args) {
//        FunctionalInterface functionalInterface = (a) -> System.out.println(a);
//        functionalInterface.abstractFunction(9);
//
//        PrintingTwoNumbers printingTwoNumbers = (x, y) ->
//                System.out.println("The two numbers are x is " + x + ", y is " + y);
//        printingTwoNumbers.printData(10, 20);

        NumbersCalculator add = (f, g) -> f + g;
        NumbersCalculator multiply = (b, c) -> b * c;
        NumbersCalculator subtract = (d, e) -> d - e;

        NumbersCalculator divide = (h, i) -> h % i;

        System.out.println(add.calculateNumbers(10, 12));
        System.out.println(multiply.calculateNumbers(10, 12));
        System.out.println(subtract.calculateNumbers(10, 5));
        System.out.println(divide.calculateNumbers(10, 2));
    }
}
