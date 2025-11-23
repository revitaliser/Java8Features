package lambda_expressions;

public class LambdaOne {
    public static void main(String[] args) {
        LambdaInterfaceOne lambdaInterfaceOne = (x) -> System.out.println("Printing Lambda Number " + 5 * x);
        lambdaInterfaceOne.abstractFunc(5);
        System.out.println("This is rakesh");
    }
}

