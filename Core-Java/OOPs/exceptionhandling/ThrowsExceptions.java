// throws is the user defined exception

class UserDefinedException extends Exception{
    public UserDefinedException(String msg){
        super(msg);
    }
}

public class ThrowsExceptions{
    public static void check(int age) throws UserDefinedException, ArithmeticException{
        if(age<18){
            throw new UserDefinedException("Age Invalid");
        }
        else{
            throw new ArithmeticException("valid");
        }
    }
    public static void main(String argv[]){
        try{
            check(17);
        }
        catch(UserDefinedException e){
            System.out.println("Exception occured: " + e);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}