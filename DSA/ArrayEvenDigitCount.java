import java.util.*;
public class ArrayEvenDigitCount {
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int[] ar = new int[n];
        for(int i=0;i<n;i++){
             ar[i] = sc.nextInt();
        }
        System.out.print(count(ar,0));
    }
    public static int count(int[] ar,int count){
        if(ar.length==0) return 0;
        for(int i=0;i<ar.length;i++){
            if(evencheck(ar[i])){
                count++;
            }
        }
        return count;
    }
    public static boolean evencheck(int num){
        int digitcount = 0;
        while(num>0){
            num/=10;
            digitcount++;
        }
        return digitcount%2==0;
    }
}