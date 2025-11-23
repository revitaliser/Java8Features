package abstraction;

public class Main {
    public static void main(String[] args) {
        Demo1 demo1 = new Demo1();
        demo1.getB();

        Demo demo = new Demo() {
            @Override
            public String getB() {
                return super.getB();
            }
        };

        demo.getB();
    }
}
