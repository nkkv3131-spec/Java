public class Exercise05 {
 public static void main(String[] args) {
  String a="This is Exercise 1", b="This is Exercise 2";
  int c=a.compareTo(b);
  System.out.println("String 1: "+a); System.out.println("String 2: "+b);
  System.out.println("\""+a+"\" is "+(c<0?"less than":c>0?"greater than":"equal to")+" \""+b+"\"");
 }
}
