import java.util.Arrays;
public class ElementInsertionInArray{
    public static void main(String argv[]){
        int[] arr = new int[5];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        int size = 3;
        int capacity = arr.length-1;
        int i=2;
        int element = 10;
        if(size<capacity){
            for(int j=size+1;j>i;j--){
                arr[j] = arr[j-1];
            }
            arr[i] = element;
            size++;
        }
        else{
            System.out.println("Array is full");
        }
        System.out.println(Arrays.toString(arr));
    }
}