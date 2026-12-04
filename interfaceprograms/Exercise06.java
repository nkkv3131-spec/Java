interface Drawable { void draw(); }
class DrawCircle implements Drawable { public void draw(){System.out.println("Drawing circle: O");} }
class DrawRectangle implements Drawable { public void draw(){System.out.println("Drawing rectangle: []");} }
class DrawTriangle implements Drawable { public void draw(){System.out.println("Drawing triangle: /\\");} }
public class Exercise06 { public static void main(String[] x){Drawable[] d={new DrawCircle(),new DrawRectangle(),new DrawTriangle()};for(Drawable a:d)a.draw();} }
