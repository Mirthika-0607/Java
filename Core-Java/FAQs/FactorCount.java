import java.util.*;
public class FactorCount{
    public static void main(String argv[]){
        int[] ar = {8,2,3,12,16};
        asSortArray(ar);
        System.out.print(Arrays.toString(ar));
        dsSortArray(ar);
        System.out.print(Arrays.toString(ar));
    }
    public static void asSortArray(int[] ar){
        for(int i=0;i<=ar.length/2;i++){
            for(int j=0;j<ar.length-1-i;j++){
                if(countFactor(ar[j]) < countFactor(ar[j+1])){
                    ar[j] += ar[j+1];
                    ar[j+1] = ar[j]-ar[j+1];
                    ar[j] = ar[j]-ar[j+1];
                }
            }
        }
    }
    public static void dsSortArray(int[] ar){
        for(int i=0;i<=ar.length/2;i++){
            for(int j=0;j<ar.length-1-i;j++){
                if(countFactor(ar[j]) > countFactor(ar[j+1])){
                    ar[j] += ar[j+1];
                    ar[j+1] = ar[j]-ar[j+1];
                    ar[j] = ar[j]-ar[j+1];
                }
            }
        }
    }
    public static int countFactor(int num){
        int count = 2;
        for(int i = 2;i<num;i++){
            if(num%i==0){
                count++;
            }
        }
        return count;
    }
}