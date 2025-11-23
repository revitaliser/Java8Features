package interfaces;

public class ResultCalculation {

    public static void main(String[] args) {
        ExperimentClass experimentClass = new ExperimentClass();
//        experimentClass.add(2, 5);
        System.out.println(experimentClass.add(2, 5));
        System.out.println(experimentClass.multiply(5, 9));
        System.out.println(experimentClass.getB());
    }
}
