package strings;

public class Example1 {
    public static void main(String[] args) {
        String a = "Hello";
        String b = "Hello";
        String c = new String("Hi");
        String d = new String("Hi");
        String e = new String("Hi").intern();
        String f = new String("Hello").intern();
        System.out.println(c.hashCode());
        System.out.println(d.hashCode());
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());

        System.out.println(a == b);//true
        System.out.println(a.equals(b));//true
        System.out.println(c == d);//false
        System.out.println(b == f);//true
        System.out.println(c.equals(d));
    }
}
