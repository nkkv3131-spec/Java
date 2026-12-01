public class Exercise02 {
 public static void main(String[] args) {
  String s="google.com";
  System.out.println("Original String : "+s);
  System.out.println("Character(unicode point) = "+s.codePointAt(1));
  System.out.println("Character(unicode point) = "+s.codePointAt(6));
 }
}
