public class Exercise16 {
 public static void main(String[] args) {
  String s="This is a sample String.";
  byte[] bytes=s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
  String copy=new String(bytes,java.nio.charset.StandardCharsets.UTF_8);
  System.out.println("The new String equals "+copy);
 }
}
