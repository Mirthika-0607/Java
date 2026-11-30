
import java.util.Arrays;

public class ElementDeletionInArray{
    public static void main(String argv[]){
        int arr[] = new int[5];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        int size = 4;
        int i = 0;
        if(i<size){
        for(int j = i;j<size-1;j++){
            arr[j]=arr[j+1];
        } 
        size--;
        arr[size]=0;
        }
        else{
            System.out.println("Invalid Index");
        }
        System.out.println(Arrays.toString(arr));   

    }
}