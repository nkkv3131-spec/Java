interface Searchable { boolean search(String keyword); }
class Document implements Searchable { String text; Document(String t){text=t;} public boolean search(String k){return text.toLowerCase().contains(k.toLowerCase());} }
class WebPage implements Searchable { String html; WebPage(String h){html=h;} public boolean search(String k){return html.replaceAll("<[^>]*>"," ").toLowerCase().contains(k.toLowerCase());} }
public class Exercise09 { public static void main(String[] x){Searchable d=new Document("Java interfaces define a contract.");Searchable w=new WebPage("<h1>Welcome</h1><p>Learn Java programming</p>");System.out.println("Document has contract: "+d.search("contract"));System.out.println("Web page has Java: "+w.search("Java"));} }
