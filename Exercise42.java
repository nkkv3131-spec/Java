public class Exercise42 {
 public static void main(String[] args){
  String[] words={"rabbit","bribe","dog"};String target="bib";
  System.out.println("The given strings are: rabbit bribe dog");System.out.println("The given word is: "+target);
  System.out.println("The strings containing all the letters of the given word are:");
  for(String w:words){int[] f=new int[256];for(char c:w.toCharArray())f[c]++;boolean ok=true;for(char c:target.toCharArray())if(--f[c]<0){ok=false;break;}if(ok)System.out.println(w);}
 }
}
