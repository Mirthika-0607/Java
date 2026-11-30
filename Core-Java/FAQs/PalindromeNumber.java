public class PalindromeNumber{
    public static void main(String argv[]){
        int num = 121;
        // logic 1
        boolean isPalindrome1 = checkPalindrome(num);
        System.out.println("Is Palindrome (using logic 1): " + isPalindrome1);
        // logic 2
        String strNum = Integer.toString(num);
        String reversedStrNum = new StringBuilder(strNum).reverse().toString();
        boolean isPalindrome2 = strNum.equals(reversedStrNum);
        System.out.println("Is Palindrome (using logic 2): " + isPalindrome2);
        
    }
    public static boolean checkPalindrome(int num){
        int original = num;
        int reversed = 0;
        while(num != 0){
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return original == reversed;
    }
}