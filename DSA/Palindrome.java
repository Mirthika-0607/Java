public class Palindrome{
    public boolean palindrome(String str){
        for(int i = 0;i<str.length()/2;i++){
            if (str.charAt(i) != str.charAt(str.length() - (i + 1))) {
                return false;
        } }
        return true;
    }
    public boolean isPalindrome(String str){
        int start = 0;
        int end = str.length()-1;
        char[] arr = str.toCharArray();
        while(start<end){
            if(arr[start] != arr[end]){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static void main(String argn[]){
        Palindrome p = new Palindrome();
        System.out.println(p.palindrome("malayalam"));
        System.out.println(p.isPalindrome("mirthika"));
    }
}