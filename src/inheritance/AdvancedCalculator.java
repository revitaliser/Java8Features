package inheritance;

public class AdvancedCalculator extends Calculator{
    int a = 60;
    public int multiply(int a, int b) {
        return a * b;
    }
    public int add(int a, int b, int c) {
        return a + b + c + 1;
    }

    public AdvancedCalculator() {
        System.out.println("hash code of Calculator" + " " +super.hashCode());
        System.out.println("This is default constructor of Advanced calculator");
    }
}
