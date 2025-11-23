package interfaces;

public interface InterfaceDemo2 {
    int add(int a, int b, int c);

    default String getC() {
        return "this is default method from InterfaceDemo2";
    }
}
