public class Exercise35 {
 static void gen(char[] a,int n,String s){if(s.length()==n){System.out.println(s);return;}for(char c:a)gen(a,n,s+c);}
 public static void main(String[] args){String s="PQR";System.out.println("The given string is: "+s);System.out.println("The permuted strings are:");gen(s.toCharArray(),s.length(),"");}
}
