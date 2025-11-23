package inheritance;

public class MainForPoly {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(1, 2, 3));

        AdvancedCalculator advancedCalculator = new AdvancedCalculator();
        System.out.println(advancedCalculator.add(1, 2, 3));

        //compile timme., it was already decided which method to call
        //this is called compile time polymorphism

        Calculator calculator1 =  new AdvancedCalculator();//upcasting
        //used ref var of parent
        //used obj of child

        calculator1.add(7, 8, 9);

        // compiler is taking me to parent class
        // run time it is calling child cass
        // this is called run time polymorphism

        // upcasting-> your object has been the parent class.

        AdvancedCalculator advancedCalculator1 = (AdvancedCalculator)calculator1;
        System.out.println(advancedCalculator1.multiply(3, 6));

        // down casting -> converting parent object into child object
    }
}
