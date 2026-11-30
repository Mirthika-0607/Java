import java.util.*;
public class ArrayInfiniteSearch{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[6];
        for(int i=0;i<6;i++){
            ar[i] = sc.nextInt();
        }
        Arrays.sort(ar);
        int target = sc.nextInt();
        int start = 0;
        int end = 1;
        while(target>ar[end]){
            int newstart = end+1;
            end = end+(end-start+1)*2;
            start = newstart;
        }
        System.out.print(binarySearch(ar,start,end,(start+end)/2,target));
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