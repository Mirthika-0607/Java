import java.util.Arrays;
public class ZeroEnd2{
    public static void main(String[] argv){
        int[] ar = {1,2,0,0,4,0,9,1,0};
        int i=0,j=8;
        while(j>i){
            if(ar[i]!=0){
                i++;
                continue;
            }
            else if(j!=0){
                ar[i] = ar[i]+ar[j];
                ar[j] = ar[i]-ar[j];
                ar[i] = ar[i]-ar[j];
                j--;
                continue;
            }
            j--;
        }
        System.out.println(Arrays.toString(ar));
    }
}