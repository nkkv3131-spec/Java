public class Exercise06 {
 public static void main(String[] args) {
  String a="This is exercise 1",b="This is Exercise 1";
  int c=a.compareToIgnoreCase(b);
  System.out.println("String 1: "+a);System.out.println("String 2: "+b);
  System.out.println("\""+a+"\" is "+(c==0?"equal to":c<0?"less than":"greater than")+" \""+b+"\"");
 }
}
