public class MissingNumber{
    public int missNum(int arr[]){
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];

            if(arr[i]>max) max = arr[i];
            if(arr[i]<min){ min = arr[i];}
        }
        int minval = min*(min-1)/2;
        int maxval = max*(max+1)/2;
        int val = maxval-minval;
        return val-sum;
    }
    public static void main(String argv[]){
        MissingNumber ms = new MissingNumber();
        System.out.println(ms.missNum(new int[]{1,3,4,5}));
        System.out.println(ms.missNum(new int[]{4,5,7}));
    
    }
}