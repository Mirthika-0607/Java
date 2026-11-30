import javax.management.InvalidApplicationException;

public class MinArrayValue{
    public int minValue(int[] arr){
        if(arr==null || arr.length ==0){
            throw new IllegalArgumentException("invalid");
        }
        int min = arr[0];
        for(int i = 1;i<arr.length;i++){
            if(arr[i]<min)
            min = arr[i];
        }
        return min;
    }
    public static void main(String argv[]){
        MinArrayValue mv = new MinArrayValue();
        try{
        System.out.println(mv.minValue(new int[]{10,70,3,11,5}));
        System.out.println(mv.minValue(new int[]{}));}
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}