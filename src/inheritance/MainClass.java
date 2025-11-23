package inheritance;

public class MainClass extends Object{
    public static void main(String[] args) {
        AdvancedCalculator advancedCalculator = new AdvancedCalculator();
        System.out.println("hash code of advanced calculator" + " " + advancedCalculator.hashCode());

        Calculator calculator = new Calculator();
        System.out.println(calculator.hashCode());

        System.out.println(advancedCalculator.a);

        Student student = new Student();
        Address address = new Address("Mustabad", "505404");
//        address.setCity("Musstabad");
//        address.setPinCode("505404");
        student.setStudentName("Rakesh");
        student.setAddress(address);
        System.out.println(student.getStudentName());

    }
}
