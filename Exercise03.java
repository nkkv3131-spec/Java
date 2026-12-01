public class Exercise03 {
 public static void main(String[] args) {
  String s="ramaresource.com";
  System.out.println("Original String : "+s);
  System.out.println("Character(unicode point) = "+s.codePointBefore(9));
  System.out.println("Character(unicode point) = "+s.codePointBefore(2));
 }
}
