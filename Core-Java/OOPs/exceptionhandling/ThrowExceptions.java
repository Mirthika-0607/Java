// Throw is used to throw an exception manulally
public class ThrowExceptions{
    public static void check(int age){
        if(age < 18){
            throw new ArithmeticException("Not valid");
        }
        else{
            System.out.println("Welcome to vote");
        }
    }
    public static void main(String[] args) {
        try {
            check(17);
            
        } catch(Exception e){
            System.out.println("Exception occured: " + e);
        }
    }
}