import java.util.*;
public class PeakElement{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        int[] ar = new int[6];
        System.out.println("Enter 6 Numbers : ");
        for(int i=0;i<6;i++){
            ar[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        ArrayList<Integer> lar = new ArrayList<>();
        for(int i=6-1;i>=0;i--){
            if(ar[i]>max){
                max = ar[i];
                lar.add(ar[i]);
            }
        }
        Collections.reverse(lar);
        System.out.println(lar);
    }
}