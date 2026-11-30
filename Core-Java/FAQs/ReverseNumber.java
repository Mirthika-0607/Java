public class ReverseNumber{
    public static void main(String argv[]){
        int num = 123;
        int reversedNum = 0;
        // logic 1
        if( num > 0){
            while(num != 0){
                reversedNum = reversedNum*10 + num%10;
                num /= 10;
            }
        }
        System.out.println("Reversed Number: " + reversedNum);
        // logic 2
        num = 123;
        String strNum = Integer.toString(num);
        String reversedStrNum = "";
        for(int i = strNum.length() - 1; i >= 0; i--){
            reversedStrNum += strNum.charAt(i);
        }
        reversedNum = Integer.parseInt(reversedStrNum);
        System.out.println("Reversed Number: " + reversedNum);
        // logic 3
        StringBuilder sb = new StringBuilder("0012300").reverse();
        System.out.println("Reversed Number: " + sb);
    }
}