public class Exercise44 {
 static String rev(String s){if(s.isEmpty())return s;return rev(s.substring(1))+s.charAt(0);}
 public static void main(String[] args){String s="The quick brown fox jumps";System.out.println("The given string is: "+s);System.out.println("The string in reverse order is:");System.out.println(rev(s));}
}
