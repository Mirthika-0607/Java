import java.util.Arrays;
public class ReverseArray{
    public int[] reverse(int arr[],int start,int end){
        if(start>end){
            return arr;
        }
        else{
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            return reverse(arr,start+1,end-1);
        }
    }
    public static void main(String argv[]){
        ReverseArray ra = new ReverseArray();
        int arr[] = ra.reverse(new int[]{1,2,3,4,5},0,4);
        System.out.println(Arrays.toString(arr));
    }
}