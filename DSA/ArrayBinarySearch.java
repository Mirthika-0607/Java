import java.util.Scanner;
import java.util.Arrays;
public class ArrayBinarySearch{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar = new int[n];
        for(int i=0;i<n;i++){
            ar[i]=sc.nextInt();
        }
        Arrays.sort(ar);
        System.out.print(binarySearch(ar,0,n,0+n/2,10));
    }
    public static boolean binarySearch(int[] ar,int s,int e,int m,int t){
        if(s>e){
            return false;
        }
        if(ar[m]==t){
            return true;
        }
        if(ar[m]>t){
            return binarySearch(ar,s,m-1,(s+m-1)/2,t);
        }
        return binarySearch(ar,m+1,e,(m+1+e)/2,t);
    }
}