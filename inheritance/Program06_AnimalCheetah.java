class Animal {
    void move() {
        System.out.println("Animal moves.");
    }
}

class Cheetah extends Animal {
    @Override
    void move() {
        System.out.println("Cheetah runs very fast.");
    }
}

public class Program06_AnimalCheetah {
    public static void main(String[] args) {
        Animal animal = new Cheetah();
        animal.move();
    }
}