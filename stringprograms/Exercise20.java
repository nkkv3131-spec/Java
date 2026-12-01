public class Exercise20 {
 public static void main(String[] args) {
  String s1=new String("Java"),s2=new String("Java"),s3=s1.intern();
  System.out.println("str1 == str2? "+(s1==s2));
  System.out.println("str1 == str3? "+(s1==s3));
 }
}
