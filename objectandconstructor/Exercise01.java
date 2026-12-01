class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}

public class Exercise01 {
    public static void main(String[] args) {
        Person person1 = new Person("Asha", 22);
        Person person2 = new Person("Rahul", 25);

        System.out.println(person1.getName() + ", " + person1.getAge());
        System.out.println(person2.getName() + ", " + person2.getAge());
    }
}
