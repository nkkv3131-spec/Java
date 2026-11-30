public class Exercise36 {
 static boolean check(String s,String a,String b,int i,int j){
  if(i==a.length()&&j==b.length())return true;
  if(i<a.length()&&a.charAt(i)==s.charAt(i+j)&&check(s,a,b,i+1,j))return true;
  if(j<b.length()&&b.charAt(j)==s.charAt(i+j)&&check(s,a,b,i,j+1))return true;
  return false;
 }
 public static void main(String[] args){
  String a="PQ",b="MNO",s="PMQNO";
  System.out.println("The given string is: "+s);
  System.out.println("The interleaving strings are "+b+" and "+a);
  System.out.println("The given string is interleaving: "+check(s,a,b,0,0));
 }
}
