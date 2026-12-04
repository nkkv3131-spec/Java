import java.util.Arrays;
interface Sortable { void sort(); }
class BubbleSort implements Sortable {
int[] a; BubbleSort(int[] v){a=Arrays.copyOf(v,v.length);}
public void sort(){for(int i=0;i<a.length-1;i++)for(int j=0;j<a.length-1-i;j++)if(a[j]>a[j+1]){int t=a[j];a[j]=a[j+1];a[j+1]=t;}}
void show(){System.out.println("Bubble sort: "+Arrays.toString(a));}
}
class SelectionSort implements Sortable {
int[] a; SelectionSort(int[] v){a=Arrays.copyOf(v,v.length);}
public void sort(){for(int i=0;i<a.length-1;i++){int m=i;for(int j=i+1;j<a.length;j++)if(a[j]<a[m])m=j;int t=a[i];a[i]=a[m];a[m]=t;}}
void show(){System.out.println("Selection sort: "+Arrays.toString(a));}
}
public class Exercise07 { public static void main(String[] x){int[] v={64,25,12,22,11};BubbleSort b=new BubbleSort(v);SelectionSort s=new SelectionSort(v);b.sort();s.sort();b.show();s.show();} }
