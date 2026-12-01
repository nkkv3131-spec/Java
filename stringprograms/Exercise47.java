public class Exercise47 {
 public static void main(String[] args){String s="accessories";int d=3;char[] a=s.toCharArray();java.util.Arrays.sort(a);StringBuilder out=new StringBuilder();boolean[] used=new boolean[a.length];arrange(a,used,out,d); }
 static void arrange(char[] a,boolean[] used,StringBuilder out,int d){
  if(out.length()==a.length){System.out.println(out);return;}
  for(int i=0;i<a.length;i++)if(!used[i]&&(i==0||a[i]!=a[i-1]||used[i-1])){
   boolean ok=true;for(int k=1;k<=d&&k<=out.length();k++)if(out.charAt(out.length()-k)==a[i])ok=false;
   if(ok){used[i]=true;out.append(a[i]);arrange(a,used,out,d);out.deleteCharAt(out.length()-1);used[i]=false;}
  }
 }
}
