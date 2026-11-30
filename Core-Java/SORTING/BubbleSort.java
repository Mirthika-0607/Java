import java.util.*;
public class BubbleSort {
    public static void main(String[] argv){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] ar = new int[n];
        for(int i=0;i<n;i++){
            ar[i] = sc.nextInt();
        }
        for(int i=0;i<n;i++){
            boolean swap = false;
            for(int j=1;j<n-i;j++){
                if(ar[j-1]>ar[j]){
                    ar[j-1]= ar[j-1]+ar[j];
                    ar[j]=ar[j-1]-ar[j];
                    ar[j-1]=ar[j-1]-ar[j];
                    swap = true;
                }
            }
            if(!swap) break;
        }
        System.out.print("Sorted Array: "+Arrays.toString(ar));
    }
}