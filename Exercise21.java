public class Exercise21 {
 public static void main(String[] args) {
  String s="The quick brown fox jumps over the lazy dog.";
  for(char c='a';c<='z';c++)System.out.print(c+" ");
  System.out.println("\n==========================");
  for(char c='a';c<='z';c++)System.out.print(s.lastIndexOf(c)+" ");
  System.out.println();
 }
}
