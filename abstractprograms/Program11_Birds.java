abstract class Bird {
    abstract void fly();
    abstract void makeSound();
}

class Eagle extends Bird {
    @Override
    void fly() {
        System.out.println("Eagle soars high using broad wings.");
    }

    @Override
    void makeSound() {
        System.out.println("Eagle makes a sharp, high-pitched call.");
    }
}

class Hawk extends Bird {
    @Override
    void fly() {
        System.out.println("Hawk glides and circles while searching for prey.");
    }

    @Override
    void makeSound() {
        System.out.println("Hawk makes a short, piercing cry.");
    }
}

public class Program11_Birds {
    public static void main(String[] args) {
        Bird eagle = new Eagle();
        Bird hawk = new Hawk();

        eagle.fly();
        eagle.makeSound();

        System.out.println();

        hawk.fly();
        hawk.makeSound();
    }
}
