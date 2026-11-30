class Constructor {
    int x;
    // constructor - A special method that is called when an object is instantiated
    // It is used to initialize the object's properties
    // Constructor type
    // parameterized constructor - A constructor that can take arguments
    // non parameterized constructor - A constructor that does not take any arguments

    public Constructor(int x) {
        this.x = x; // Set the initial value of x
        // this keyword is used to refer to the current object's instance variable
        System.out.println("Constructor called! Value of x is: " + x);
    }
    public Constructor(int a, int b, int c) {
        System.out.println("Constructor with 3 parameters called! Values are: " + a + ", " + b + ", " + c);
        //a,b,c are local variables so they cannot be accessed outside the constructor
        // Local variables are variables that are declared within a method, constructor, or block and can only be accessed within that method, constructor, or block
    }
}
public class Constructors {
    public static void main(String[] args) {
        Constructor myObj = new Constructor(5); // Create an object of class Constructors (This will call the constructor)
        System.out.println("Value of x: " + myObj.x); // Print the value of x

        Constructor myObj2 = new Constructor(10,20,30); // Create an object of class Constructors (This will call the constructor with 3 parameters)
    }
}