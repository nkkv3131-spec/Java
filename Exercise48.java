public class Exercise48 {
 public static void main(String[] args){String s="abrambabasc";StringBuilder out=new StringBuilder();for(int i=0;i<s.length();){if(s.charAt(i)=='b'){i++;}else if(i+1<s.length()&&s.substring(i,i+2).equals("ac"))i+=2;else out.append(s.charAt(i++));}System.out.println("The given string is: "+s);System.out.println("After removing the new string is: "+out);}
}
