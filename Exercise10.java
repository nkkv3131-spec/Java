public class Exercise10 {
 public static void main(String[] args) {
  String s="example.com";
  StringBuffer b=new StringBuffer("example.com");
  System.out.println("Comparing "+s+" and "+b+": "+s.contentEquals(b));
  b=new StringBuffer("Example.com");
  System.out.println("Comparing Example.com and "+s+": "+s.contentEquals(b));
 }
}
