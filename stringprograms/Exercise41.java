public class Exercise41 {
 public static void main(String[] args){
  String s="the quick brown fox",mask="queen";StringBuilder out=new StringBuilder();
  for(char c:s.toCharArray())out.append(mask.indexOf(c)>=0?' ':c);
  System.out.println("The given string is: "+s);System.out.println("The given mask string is: "+mask);System.out.println("The new string is: "+out);
 }
}
