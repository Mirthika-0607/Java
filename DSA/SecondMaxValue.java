public class SecondMaxValue{
    public int secondMax(int[] arr){
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secondmax = max;
                max = arr[i];
            }
            else{
                if(arr[i]>secondmax && arr[i]!=max){
                    secondmax = arr[i];
                }
            }
        }
        return secondmax;
    }
    public int thirdMax(int[] arr){
        int max = Integer.MIN_VALUE;
        int secondmax = Integer.MIN_VALUE;
        int thirdmax = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                thirdmax = secondmax;
                secondmax = max;
                max = arr[i];
            }
            else if(arr[i]>secondmax && arr[i]!=max){
                thirdmax = secondmax;
                secondmax = arr[i];
            }
            else if(arr[i]>thirdmax && arr[i]!=max && arr[i]!=secondmax){
                thirdmax = arr[i];
            }
        }
        return thirdmax;
    }
    public static void main(String argv[]){
        double now = System.currentTimeMillis() ;
        SecondMaxValue sc = new SecondMaxValue();
        System.out.println(sc.secondMax(new int[]{90,99,99,45,23,24,61,90,67,11}));
        System.out.println(sc.thirdMax(new int[]{90,99,99,45,23,24,61,90,67,11}));
        System.out.println((now-System.currentTimeMillis()));  
    }
}