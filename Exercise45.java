public class Exercise45 {
 public static void main(String[] args){String s="Reverse words in a given string";String[] w=s.split(" ");StringBuilder b=new StringBuilder();for(int i=w.length-1;i>=0;i--){if(b.length()>0)b.append(' ');b.append(w[i]);}System.out.println("The given string is: "+s);System.out.println("The new string after reversed the words: "+b);}
}
