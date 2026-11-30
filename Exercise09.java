public class Exercise09 {
 public static void main(String[] args) {
  String s="example.com";
  System.out.println("Comparing "+s+" and "+s+": "+s.contentEquals("example.com"));
  System.out.println("Comparing Example.com and "+s+": "+"Example.com".contentEquals(s));
 }
}
