package streams;

import java.io.Serializable;

public class Dog implements AnimalInterface, Serializable {
    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }
}
