import java.util.*;
public class BracketValid{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        BracketValid bv = new BracketValid();
        if(bv.isValid(input)){
            System.out.println("Valid");
        }
        else{
            System.out.println("Invalid");
        }
    }
    public boolean isValid(String input){
        Stack<Character> stack = new Stack<> ();
        String op = "+-%*";
        char prev = ' ';
        for(int i=0;i<input.length();i++){
            char ch = input.charAt(i);
            if(ch == '('||ch == '['||ch == '{'){
                stack.push(ch);
            }
            else if(ch == ')'||ch == ']'||ch == '}'){
                if(stack.isEmpty()){
                    return false;
                }
                char top = stack.pop();
                if(!((ch == ')' && top == '(') ||
                (ch == ']' && top == '[') ||
                (ch == '}' && top == '{') )){
                    return false;
                }
            }
            if(op.indexOf(ch) != -1){
                if(i == 0 || i == input.length()-1){
                    return false;
                }
                if(op.indexOf(prev) != -1){
                    return false;
                }
            }
            prev = ch;
        }
        return stack.isEmpty();
    }
}