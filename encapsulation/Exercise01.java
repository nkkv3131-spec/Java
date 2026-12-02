class Person {
    private String name;
    private int age;
    private String country;

    public Person(String name, int age, String country) {
        this.name = name; setAge(age); this.country = country;
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative.");
        this.age = age;
    }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
}
public class Exercise01 {
    public static void main(String[] args) {
        Person p = new Person("Nikhil", 21, "India");
        System.out.println(p.getName() + ", " + p.getAge() + ", " + p.getCountry());
        p.setName("Rahul"); p.setAge(22); p.setCountry("Canada");
        System.out.println(p.getName() + ", " + p.getAge() + ", " + p.getCountry());
    }
}
