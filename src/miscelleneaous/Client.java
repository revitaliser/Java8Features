package miscelleneaous;

public class Client {

    public static void main(String[] args) {
       Logger instance = Logger.getInstance();
       instance.printData("THIS IS LOGGING");

       Logger instance1 = Logger.getInstance();
       System.out.println(instance1);
       System.out.println(instance);

    }
}
