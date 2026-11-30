import java.util.Arrays;
public class RemoveEvenInt{
    public int[] removeEven(int[] arr){
        int oddcount =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                oddcount++;
            }
        }
        int[] oddarr = new int[oddcount];
        int idx =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2!=0){
                oddarr[idx] = arr[i];
                idx++;
            }
        }
        return oddarr;
    }
    public static void main(String[] argv){
        RemoveEvenInt rm = new RemoveEvenInt();
        int[] arr = rm.removeEven(new int[]{1,2,3,4,5,6,7,8,9,10});
        for(int i:arr){System.out.println(i);}
        System.out.println(Arrays.toString(arr)); // [1, 3, 5, 7, 9]
        System.out.println(Arrays.deepToString(new int[][]{{1,2,3},{4,5,6}})); // [[1, 2, 3], [4, 5, 6]]
    }
}