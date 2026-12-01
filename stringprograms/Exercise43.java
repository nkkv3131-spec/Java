public class Exercise43 {
 public static void main(String[] args){
  String s="test string";int[] f=new int[65536];for(char c:s.toCharArray())f[c]++;
  char best=' ';for(char c:s.toCharArray())if(f[c]>f[best])best=c;
  System.out.println("The given string is: "+s);System.out.println("Max occurring character in the given string is: "+best);
 }
}
