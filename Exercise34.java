public class Exercise34 {
 public static void main(String[] args) {
  String s="successes";int[] f=new int[65536];
  for(char c:s.toCharArray())f[c]++;
  char first=0,second=0;int max1=0,max2=0;
  for(char c:s.toCharArray())if(f[c]>0){
   if(f[c]>max1){max2=max1;second=first;max1=f[c];first=c;}
   else if(f[c]>max2&&c!=first){max2=f[c];second=c;}
   f[c]=0;
  }
  System.out.println("The given string is: "+s);
  System.out.println("The second most frequent char in the string is: "+second);
 }
}
