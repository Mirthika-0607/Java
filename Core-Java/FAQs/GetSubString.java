import java.util.*;
public class GetSubString{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i = 0;i<str2.length();i++){
            for(int j = 0;j<str1.length();j++){
                if(str2.charAt(i) == str1.charAt(j)){
                    if(min > j){
                        min = j;
                    }
                    if(max < j){
                        max = j;
                    }
                    break;
                }
            }
        }
        for(int i = min;i<=max;i++){
            System.out.print(str1.charAt(i));
        }
        // System.out.print(str1.substring(min, max + 1)); 
    }
}