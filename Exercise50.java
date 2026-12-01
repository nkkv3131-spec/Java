public class Exercise50 {
 public static void main(String[] args){
  String s="ramaresource.com";int[] f=new int[65536];for(char c:s.toCharArray())f[c]++;
  System.out.println("The given string is: "+s);System.out.println("The duplicate characters and counts are:");
  for(char c:s.toCharArray())if(f[c]>1){System.out.println(c+" appears "+f[c]+" times");f[c]=0;}
 }
}
