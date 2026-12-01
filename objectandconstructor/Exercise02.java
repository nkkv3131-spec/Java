class Dog {
    private String name;
    private String breed;

    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    public void setName(String name) { this.name = name; }
    public void setBreed(String breed) { this.breed = breed; }
    public String getName() { return name; }
    public String getBreed() { return breed; }
}

public class Exercise02 {
    public static void main(String[] args) {
        Dog dog1 = new Dog("Bruno", "Labrador");
        Dog dog2 = new Dog("Milo", "Beagle");

        dog1.setName("Max");
        dog1.setBreed("Golden Retriever");
        dog2.setName("Charlie");
        dog2.setBreed("German Shepherd");

        System.out.println(dog1.getName() + " - " + dog1.getBreed());
        System.out.println(dog2.getName() + " - " + dog2.getBreed());
    }
}
