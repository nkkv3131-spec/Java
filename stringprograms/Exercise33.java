public class Exercise33 {
 static void go(String a,String b,String out){
  if(a.isEmpty()&&b.isEmpty()){System.out.println(out);return;}
  if(!a.isEmpty())go(a.substring(1),b,out+a.charAt(0));
  if(!b.isEmpty())go(a,b.substring(1),out+b.charAt(0));
 }
 public static void main(String[] args){System.out.println("Interleavings:");go("WX","YZ","");}
}
