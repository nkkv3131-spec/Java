interface Shape { double getArea(); }
class Rect implements Shape { double l,w; Rect(double l,double w){this.l=l;this.w=w;} public double getArea(){return l*w;} }
class Circ implements Shape { double r; Circ(double r){this.r=r;} public double getArea(){return Math.PI*r*r;} }
class Tri implements Shape { double b,h; Tri(double b,double h){this.b=b;this.h=h;} public double getArea(){return b*h/2;} }
public class Exercise01 { public static void main(String[] x) {
Shape[] s={new Rect(10,5),new Circ(4),new Tri(6,8)};
for(Shape a:s) System.out.printf("%s area: %.2f%n",a.getClass().getSimpleName(),a.getArea()); }}
