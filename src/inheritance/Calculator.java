package inheritance;

public class Calculator {
    int a = 20;

    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public Calculator() {
        System.out.println("This is default constructor of Calculator");
    }
}
