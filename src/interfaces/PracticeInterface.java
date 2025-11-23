package interfaces;

public interface PracticeInterface {
    int add(int a, int b);

    int multiply(int a, int b);

    default String getB() {
        return "This is in Practice Interface";
    }
}
