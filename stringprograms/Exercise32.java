public class Exercise32 {
 public static void main(String[] args) {
  String s="thequickbrownfoxxofnworbquickthe",best="";
  for(int i=0;i<s.length();i++)for(int j=i+1;j<=s.length();j++){
   String t=s.substring(i,j);String r=new StringBuilder(t).reverse().toString();
   if(t.equals(r)&&t.length()>best.length())best=t;
  }
  System.out.println("The given string is: "+s);
  System.out.println("The longest palindrome substring in the given string is: "+best);
  System.out.println("The length of the palindromic substring is: "+best.length());
 }
}
