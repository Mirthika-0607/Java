import java.util.*;
public class FibonacciSeries{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        String[] ar = sc.nextLine().split(" ");
        ArrayList<Integer> Fibnum = new ArrayList<>();
        for(int i=0;i<ar.length;i++){
            int num = Integer.parseInt(ar[i]);
            if(checkFib(num)){
                Fibnum.add(num);
            }
        }
        System.out.println(Fibnum);
    }
    public static boolean checkFib(int num){
        int a = -1,b = 1,c=a+b;
        while(c<=num){
            if(c==num) return true;
            a=b;
            b=c;
            c=a+b;
        }
        return false;
    }
}