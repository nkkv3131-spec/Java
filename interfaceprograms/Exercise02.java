interface Animal { void bark(); }
class Dog implements Animal { public void bark(){System.out.println("Dog is barking");} }
public class Exercise02 { public static void main(String[] x){new Dog().bark();} }
