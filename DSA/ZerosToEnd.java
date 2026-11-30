import java.util.Arrays;
public class ZerosToEnd{
    public int[] zeroToEnd(int[] arr){
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0 && arr[j]==0){
                int temp = arr[i];
                arr[i] =arr[j];
                arr[j]=temp;
            }
            if(arr[j]!=0)
            j++;
        }
        return arr;
    }
    public static void main(String argv[]){
        ZerosToEnd ze = new ZerosToEnd();
        System.out.println(Arrays.toString(ze.zeroToEnd(new int[]{1,2,0,3,4,0,5,0,0,2})));
}
}