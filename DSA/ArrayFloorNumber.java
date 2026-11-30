// ans <= target
import java.util.Scanner;
import java.util.Arrays;
public class ArrayFloorNumber{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar = new int[n];
        for(int i = 0;i < n;i++){
            ar[i] = sc.nextInt();
        }
        Arrays.sort(ar);
        binarySearch(ar,0,n-1,0+((n-1-0)/2),10 ,-1);
    }
    public static int binarySearch(int[] ar,int s,int e,int m,int t, int ans){
        if(s>e){
            return ans;
        }
        if(ar[m]==t){
            return ar[m];
        }
        if(ar[m]>t){
            return binarySearch(ar, s, m-1, s+((m-1 - s)/2), t, ans);
        }
        else{
            ans = binarySearch(ar, m+1, e, m+1+((e-(m+1))/2), t, ans);
            return ans==-1?ar[m]:ans;
        }
    }
}