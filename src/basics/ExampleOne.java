package basics;

public class ExampleOne {
    public static void main(String[] args) {
        System.out.println("hello world");
        System.out.println("this is rakesh");
        System.out.println("this is example one");
//        String a = "abc";
//        String b = "abc";
//        System.out.println(a == b);
        String c = new String("Rakesh");
        String d = new String("Rakesh");
        System.out.println(c.equals(d));
        System.out.println(c.hashCode());
        System.out.println(d.hashCode());

    }
}
