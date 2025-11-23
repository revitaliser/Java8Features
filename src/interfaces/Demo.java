package interfaces;

public class Demo implements InterfaceDemo, InterfaceDemo2{
    @Override
    public int add(int a, int b) {
        return  a + b;
    }

    @Override
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    @Override
    public String getC() {
        return InterfaceDemo2.super.getC();
    }
//    @Override
//    public int add(int a, int b) {
//        return a + b;
//    }
}
