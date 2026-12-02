class Animal {
    void Sound() {
        System.out.println("Animal makes a sound.");
    }
}

class Bird extends Animal {
    @Override
    void Sound() {
        System.out.println("Bird says: Tweet tweet!");
    }
}

class Cat extends Animal {
    @Override
    void Sound() {
        System.out.println("Cat says: Meow!");
    }
}

public class Program01_AnimalSound {
    public static void main(String[] args) {
        Animal bird = new Bird();
        Animal cat = new Cat();

        bird.Sound();
        cat.Sound();
    }
}