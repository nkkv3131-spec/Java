public class Exercise38 {
 public static void main(String[] args){
  String s="ramaresource.com";StringBuilder out=new StringBuilder();java.util.Set<Character> seen=new java.util.LinkedHashSet<>();
  for(char c:s.toCharArray())if(seen.add(c))out.append(c);
  System.out.println("The given string is: "+s);
  System.out.println("After removing duplicates characters the new string is: "+out);
 }
}
