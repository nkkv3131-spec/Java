public class Exercise40 {
 public static void main(String[] args){
  String s="abcdefghijklmnopqrstuvwxy";int n=5;
  if(s.length()%n!=0){System.out.println("String length must divide evenly into "+n+" parts.");return;}
  int size=s.length()/n;System.out.println("The given string is: "+s);System.out.println("The string divided into "+n+" parts and they are:");
  for(int i=0;i<s.length();i+=size)System.out.println(s.substring(i,i+size));
 }
}
