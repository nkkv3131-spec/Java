public class Exercise46 {
 public static void main(String[] args){String s="This is a test string";String[] w=s.split(" ");StringBuilder b=new StringBuilder();for(String word:w){if(b.length()>0)b.append(' ');b.append(new StringBuilder(word).reverse());}System.out.println("The given string is: "+s);System.out.println("The string reversed word by word is: "+b);}
}
