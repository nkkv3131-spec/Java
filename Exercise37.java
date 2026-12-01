public class Exercise37 {
 public static void main(String[] args){
  String s="pickoutthelongestsubstring";int start=0,bestStart=0,best=0;
  java.util.Map<Character,Integer> map=new java.util.HashMap<>();
  for(int i=0;i<s.length();i++){char c=s.charAt(i);if(map.containsKey(c)&&map.get(c)>=start)start=map.get(c)+1;map.put(c,i);if(i-start+1>best){best=i-start+1;bestStart=start;}}
  String sub=s.substring(bestStart,bestStart+best);
  System.out.println("Input String : "+s);System.out.println("The longest substring : "+sub.chars().mapToObj(c->(char)c).toList());
  System.out.println("The longest Substring Length : "+best);
 }
}
