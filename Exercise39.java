public class Exercise39 {
 public static void main(String[] args){
  String s="gibblegabbler";int[] f=new int[65536];for(char c:s.toCharArray())f[c]++;
  char ans='\0';for(char c:s.toCharArray())if(f[c]==1){ans=c;break;}
  System.out.println("The given string is: "+s);System.out.println("The first non repeated character in String is: "+ans);
 }
}
