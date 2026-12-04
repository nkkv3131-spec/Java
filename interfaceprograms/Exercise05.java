interface Resizable { void resizeWidth(int width); void resizeHeight(int height); }
class ResizeRect implements Resizable {
int width,height; ResizeRect(int w,int h){width=w;height=h;}
public void resizeWidth(int w){if(w<=0)throw new IllegalArgumentException();width=w;}
public void resizeHeight(int h){if(h<=0)throw new IllegalArgumentException();height=h;}
void display(){System.out.println("Width: "+width+", Height: "+height);}
}
public class Exercise05 { public static void main(String[] x){ResizeRect r=new ResizeRect(10,5);r.display();r.resizeWidth(20);r.resizeHeight(12);r.display();} }
