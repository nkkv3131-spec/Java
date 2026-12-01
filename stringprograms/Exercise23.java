public class Exercise23 {
 public static void main(String[] args) {
  String a="abcdefghijklmnop",b="abcdefghijklmnopqrstuvwxabcdefghijklmnop";
  System.out.println("str1[0 - 7] == str2[28 - 35]? "+a.regionMatches(0,b,28,8));
  System.out.println("str1[9 - 15] == str2[9 - 15]? "+a.regionMatches(9,b,9,7));
 }
}
