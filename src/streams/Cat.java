package streams;

import java.io.Serializable;

public class Cat implements AnimalInterface, Serializable {
    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }
}
