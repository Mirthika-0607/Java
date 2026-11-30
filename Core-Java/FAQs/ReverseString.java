public class ReverseString{
    public static void main(String argv[]){
        String original = "Hello, World!";
        // logic 1
        String reversed1 = reverseString(original);
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed1);
        // logic 2
        String reversed2 = new StringBuilder(original).reverse().toString();
        System.out.println("Reversed using StringBuilder: " + reversed2);
        // logic 3
        String reversed3 = new StringBuffer(original).reverse().toString();
        System.out.println("Reversed using StringBuffer: " + reversed3);
    }
    public static String reverseString(String str){
        StringBuilder reversed = new StringBuilder();
        for(int i = str.length() - 1; i >= 0; i--){
            reversed.append(str.charAt(i));
        }
        return reversed.toString();
    }  
}