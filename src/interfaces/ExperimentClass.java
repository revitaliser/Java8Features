package interfaces;

public class ExperimentClass implements PracticeInterface, PracticeInterface1{

    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int multiply(int a, int b) {
        return a * b;
    }

    @Override
    public String getB() {
       return PracticeInterface1.super.getB();
    }

}
