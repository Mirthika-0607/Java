public class SecondLargestElement{
    public static void main(String argv[]){
        int[] arr = {15,17,4,16,5,2};
        int largest1 = Integer.MIN_VALUE;
        int largest2 = Integer.MIN_VALUE;
        for(int i=0;i<6;i++){
            if(arr[i]>largest1){
                largest2 = largest1;
                largest1 = arr[i];
            }
            else if(arr[i]>largest2){
                largest2 = arr[i];
            }
        }
        System.out.println(largest2);
    }
}