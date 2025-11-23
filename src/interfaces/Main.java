package interfaces;

public class Main {
    public static void main(String[] args) {
        Demo demo = new Demo();
        System.out.println(demo.add(1, 2));
        System.out.println(demo.add(1, 3, 5));
        System.out.println(demo.getC());
    }
}
