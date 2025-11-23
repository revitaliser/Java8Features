package exception;

public class CustomExceptionDemo {

    public static void main(String[] args) throws AgeChecker {
        int age = 2;
        checkAge(age);

//        try {
//            checkAge(age);
//        } catch(Exception e) {
//            e.printStackTrace();
//        }
    }

    private static void checkAge(int age) throws AgeChecker {
        if (age < 18) {
            throw new AgeChecker("Age is invalid");
        }
    }
}
