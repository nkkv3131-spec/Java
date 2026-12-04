interface Flyable { void fly_obj(); }
class Spacecraft implements Flyable { public void fly_obj(){System.out.println("Spacecraft flies through space.");} }
class Airplane implements Flyable { public void fly_obj(){System.out.println("Airplane flies in the sky.");} }
class Helicopter implements Flyable { public void fly_obj(){System.out.println("Helicopter flies using its rotor.");} }
public class Exercise03 { public static void main(String[] x){
Flyable[] a={new Spacecraft(),new Airplane(),new Helicopter()}; for(Flyable f:a)f.fly_obj();} }
