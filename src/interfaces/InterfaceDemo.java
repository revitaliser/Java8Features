package interfaces;

public interface InterfaceDemo {

    public static final int a = 2;

    public abstract int add(int a, int b);

    static String getB() {
        return "This is static method from InterfaceDemo";
    }

    default String getC() {
        return "this is default method from InterfaceDemo";
    }



}
