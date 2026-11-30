import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;
public class ExtraBracket{
    public static void main(String argv[]){
        Scanner sc = new Scanner(System.in);
        String exp = sc.nextLine();
        ExtraBracket eb = new ExtraBracket();
        System.out.println(eb.removeExtraBracket(exp));
    }
    public String removeExtraBracket(String input){
        StringBuilder sb = new StringBuilder();
        Set<Integer> set = new HashSet<>();
        Stack<Integer> stack = new Stack<>();
        for(int i = 0;i<input.length();i++){
            char ch = input.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(i);
            }
            else if(ch == ')' || ch ==']' || ch == '}'){
                if(stack.isEmpty()){
                    set.add(i);
                    continue;
                }
                char top = input.charAt(stack.peek());
                if(((ch == ')' && top == '(') ||
                (ch == ']' && top == '[') ||
                (ch == '}' && top == '{') )){
                    stack.pop();
                }
                else{
                    set.add(i);
                }
            }
        }
        while(!stack.isEmpty()){
            set.add(stack.pop());
        }
        for(int i = 0;i<input.length();i++){
            if(!set.contains(i)){
                sb.append(input.charAt(i));
            }
        }
        return sb.toString();

    }
}