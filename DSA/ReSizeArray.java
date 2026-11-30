public class ReSizeArray{
    public int resize(int[] arr,int cap){
        int temp[] = new int[cap];
        for(int i=0;i<arr.length;i++){
            temp[i] = arr[i];
        }
        arr =temp;
        return arr.length;
    }
    public static void main(String argv[]){
        ReSizeArray rs = new ReSizeArray();
        System.out.println(rs.resize(new int[]{1,2,3}, 5));
    }
}