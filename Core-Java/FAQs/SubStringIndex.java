import java.util.*;
public class SubStringIndex{
    public static void main(String[] argv){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        int num = isSubString(str1,str2);
        System.out.print(num);
    }
    public static int isSubString(String s1, String s2){
        int l1 = s1.length();
        int l2 = s2.length();
        if(l1 < l2){
            return -1;
        }
        for(int i=0;i<=l1-l2;i++){
            int j=0;
            for(j=0;j<l2;j++){
                if(s1.charAt(j+i) != s2.charAt(j)){
                    break;
                }
            }
            if(j==l2){
                return i;
            }
        }
        return -1;
    }
}