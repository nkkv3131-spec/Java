import java.util.Arrays;
interface DescendingSortable { void sort(int[] array); }
class QuickSort implements DescendingSortable {
public void sort(int[] a){quick(a,0,a.length-1);}
void quick(int[] a,int lo,int hi){if(lo<hi){int p=part(a,lo,hi);quick(a,lo,p-1);quick(a,p+1,hi);}}
int part(int[] a,int lo,int hi){int pivot=a[hi],i=lo-1;for(int j=lo;j<hi;j++)if(a[j]>pivot){i++;int t=a[i];a[i]=a[j];a[j]=t;}int t=a[i+1];a[i+1]=a[hi];a[hi]=t;return i+1;}
}
class MergeSort implements DescendingSortable {
public void sort(int[] a){mergeSort(a,0,a.length-1);}
void mergeSort(int[] a,int l,int r){if(l>=r)return;int m=(l+r)/2;mergeSort(a,l,m);mergeSort(a,m+1,r);merge(a,l,m,r);}
void merge(int[] a,int l,int m,int r){int[] t=new int[r-l+1];int i=l,j=m+1,k=0;while(i<=m&&j<=r)t[k++]=a[i]>=a[j]?a[i++]:a[j++];while(i<=m)t[k++]=a[i++];while(j<=r)t[k++]=a[j++];System.arraycopy(t,0,a,l,t.length);}
}
public class Exercise11 { public static void main(String[] x){int[] a={5,2,9,1,7,3},b=Arrays.copyOf(a,a.length);new QuickSort().sort(a);new MergeSort().sort(b);System.out.println("Quick sort descending: "+Arrays.toString(a));System.out.println("Merge sort descending: "+Arrays.toString(b));} }
