class Animal {
    void eat() {
        System.out.println("Animal eats food.");
    }

    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Lion extends Animal {
    @Override
    void eat() {
        System.out.println("Lion eats meat.");
    }

    @Override
    void sound() {
        System.out.println("Lion roars: Roar!");
    }
}

class Tiger extends Animal {
    @Override
    void eat() {
        System.out.println("Tiger eats meat.");
    }

    @Override
    void sound() {
        System.out.println("Tiger growls: Grrr!");
    }
}

class Panther extends Animal {
    @Override
    void eat() {
        System.out.println("Panther eats meat.");
    }

    @Override
    void sound() {
        System.out.println("Panther growls.");
    }
}

public class Program10_WildAnimals {
    public static void main(String[] args) {
        Animal[] animals = {new Lion(), new Tiger(), new Panther()};

        for (Animal animal : animals) {
            animal.eat();
            animal.sound();
        }
    }
}