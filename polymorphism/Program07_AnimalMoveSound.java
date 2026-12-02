class Animal {
    void move() {
        System.out.println("Animal moves.");
    }

    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}

class Bird extends Animal {
    @Override
    void move() {
        System.out.println("Bird flies through the air.");
    }

    @Override
    void makeSound() {
        System.out.println("Bird chirps: Tweet tweet!");
    }
}

class Panthera extends Animal {
    @Override
    void move() {
        System.out.println("Panthera walks on four legs and can run swiftly.");
    }

    @Override
    void makeSound() {
        System.out.println("Panthera roars.");
    }
}

public class Program07_AnimalMoveSound {
    public static void main(String[] args) {
        Animal[] animals = {new Bird(), new Panthera()};

        for (Animal animal : animals) {
            animal.move();
            animal.makeSound();
        }
    }
}