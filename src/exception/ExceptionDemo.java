package exception;

public class ExceptionDemo {
    public int devide(int a, int b) {
        return a / b;
    }
    public static void main(String[] args) {
        ExceptionDemo exceptionDemo = new ExceptionDemo();
        try {
            System.out.println(exceptionDemo.devide(4, 0));
        } catch (Exception e) {
//            e.printStackTrace();
            System.out.println(e);
        }
        System.out.println("I am out of the exception");
//        try {
//            exception();
//        } catch (Exception e) {
//            System.out.println(e);;
//        }


    }

    public static String customException() throws Exception {
        throw new Exception("The b vale is invalid, please change its value");
    }

//    public static String exception() throws Exception {

//        throw new Exception("this is thrown from exception");
//    }
}
