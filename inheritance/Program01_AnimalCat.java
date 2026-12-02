class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Bark! Bark!");
    }
}

public class Program01_AnimalCat {
    public static void main(String[] args) {
        Animal animal = new Cat();
        animal.makeSound();
    }
}