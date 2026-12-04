interface Playable { void play(); }
class Football implements Playable { public void play(){System.out.println("Playing football.");} }
class Volleyball implements Playable { public void play(){System.out.println("Playing volleyball.");} }
class Basketball implements Playable { public void play(){System.out.println("Playing basketball.");} }
public class Exercise08 { public static void main(String[] x){Playable[] p={new Football(),new Volleyball(),new Basketball()};for(Playable a:p)a.play();} }
