// exception is a runtime error that occurs when the program is running
// exception vs error
// exception is an event that occurs during the execution of a program that disrupts the normal flow of instructions
// error is a serious problem that a reasonable application should not try to catch
public class ArithmeticExceptions {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        try {
            int c = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + c);
        } catch (ArithmeticException e) { // e is the exception object
            System.out.println("b is 0");
        } catch (Exception e) { // ONE TRY BLOCK HAVE MORE THAN ONE CATCH BLOCK
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            System.out.println("finally block"); // finally block gets executed always whether exception occurs or not
        }
        System.out.println("End of the program");                                                                   
    }
}
