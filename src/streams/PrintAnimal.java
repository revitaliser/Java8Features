package streams;

import java.io.Serializable;

public class PrintAnimal<T extends AnimalInterface & Serializable> {
    T data;

    public PrintAnimal(T data) {
        this.data = data;
    }

    public void printData() {
        System.out.println(data);
    }

    public static void main(String[] args) {
        PrintAnimal<Cat> printAnimal = new PrintAnimal<Cat>(new Cat());
    }
}
