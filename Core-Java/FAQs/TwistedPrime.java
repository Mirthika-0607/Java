import java.util.*;
public class TwistedPrime{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(isPrime(num) &&(isPrime(reverseNum(num)))){
            System.out.println("TwistedPrime");
        }
        else{
            System.out.println("NotATwistedPrime");
        }
    }
    public static boolean isPrime(int num){
        if(num != 2 && (num%2==0 || num < 2)){
            return false;
        }
        for(int i=2;i<Math.sqrt(num);i++){
            if(num%i==0){
                return false;
            }
        }
        return true;
    }
    public static int reverseNum(int num){
        int rev = 0;
        while(num > 0){
            rev = rev*10 + (num%10);
            num /= 10;
        }
        return rev;
    }
}