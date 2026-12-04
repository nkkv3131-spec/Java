abstract class Animal {
    abstract void eat();
    abstract void sleep();
}

class Lion extends Animal {
    @Override
    void eat() {
        System.out.println("Lion eats meat.");
    }

    @Override
    void sleep() {
        System.out.println("Lion rests for many hours, often in the shade.");
    }
}

class Tiger extends Animal {
    @Override
    void eat() {
        System.out.println("Tiger hunts and eats meat.");
    }

    @Override
    void sleep() {
        System.out.println("Tiger sleeps in a secluded resting place.");
    }
}

class Deer extends Animal {
    @Override
    void eat() {
        System.out.println("Deer eats grass, leaves, and other plants.");
    }

    @Override
    void sleep() {
        System.out.println("Deer rests in a sheltered area while staying alert.");
    }
}

public class Program04_AnimalEatSleep {
    public static void main(String[] args) {
        Animal[] animals = {new Lion(), new Tiger(), new Deer()};

        for (Animal animal : animals) {
            animal.eat();
            animal.sleep();
            System.out.println();
        }
    }
}
