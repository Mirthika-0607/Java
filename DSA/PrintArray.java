public class PrintArray{
    public void print(int[] arr){
        for(int i: arr){
            System.out.println(i);
        }
    }
    public static void main(String argv[]){
        PrintArray ob = new PrintArray();
        ob.print(new int[]{1,2,3});
    }
}