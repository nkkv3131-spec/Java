abstract class Person {
    abstract void eat();
    abstract void exercise();
}

class Athlete extends Person {
    @Override
    void eat() {
        System.out.println("Athlete eats a balanced diet with enough protein and carbohydrates.");
    }

    @Override
    void exercise() {
        System.out.println("Athlete follows a regular, intensive training routine.");
    }
}

class LazyPerson extends Person {
    @Override
    void eat() {
        System.out.println("Lazy person often chooses convenient meals and snacks.");
    }

    @Override
    void exercise() {
        System.out.println("Lazy person rarely exercises and prefers relaxing.");
    }
}

public class Program08_PersonEatExercise {
    public static void main(String[] args) {
        Person athlete = new Athlete();
        Person lazyPerson = new LazyPerson();

        athlete.eat();
        athlete.exercise();

        System.out.println();

        lazyPerson.eat();
        lazyPerson.exercise();
    }
}
