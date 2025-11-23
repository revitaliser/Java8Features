package streams;

public class MainClass {
    public static void main(String[] args) {
        AnimalInterface animalInterface = new Cat();
        Cat cat = new Cat();
        cat.eat();
        animalInterface.eat();
    }
}
