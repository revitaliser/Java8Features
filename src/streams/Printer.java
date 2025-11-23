package streams;

public class Printer<T> {

    T data;

    public Printer(T data) {
        this.data = data;
    }

    public void print() {
        System.out.println(data);
    }

    public static void main(String[] args) {
        Printer<Integer> printer = new Printer<>(10);
        printer.print();
        printData(20);
        printData("Rakesh");
        printData("Nirati");
        printData("IT SPECIALIST");
    }

    public static<T> void printData(T data) {
        System.out.println(data);
    }
}
