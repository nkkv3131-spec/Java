public class Exercise49 {
 public static void main(String[] args){
  String s="godisgood";java.util.LinkedHashMap<Character,Integer> f=new java.util.LinkedHashMap<>();
  System.out.println("String: "+s);
  for(char c:s.toCharArray()){f.put(c,f.getOrDefault(c,0)+1);char ans='\0';for(var e:f.entrySet())if(e.getValue()==1){ans=e.getKey();break;}
   System.out.println("Reading: "+c);System.out.println("The first non-repeating character so far is: "+(ans=='\0'?"none":ans));}
 }
}
