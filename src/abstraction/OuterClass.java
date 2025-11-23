package abstraction;

import org.w3c.dom.ls.LSOutput;

public class OuterClass {
    private int a = 20;
    public int c = 10;
    public static int d = 40;

    public class InnerClass {
        private int b = 30;

        public void printInnerDate() {
            System.out.println(OuterClass.d);
            OuterClass outerClass = new OuterClass();
            System.out.println(outerClass.a);
            System.out.println(outerClass.c);
        }
    }

    public static void main(String[] args) {
        OuterClass outerClass = new OuterClass();
        System.out.println(outerClass.a);

        InnerClass innerClass = outerClass.new InnerClass();
        System.out.println(innerClass.b);
//        InnerClass innerClass = new OuterClass.InnerClass();
//        innerClass.printInnerDate();
    }
}
