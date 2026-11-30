class AccessModifiersTest {
    private int privateVar; // This variable is private
    protected int protectedVar; // This variable is protected
    public int publicVar; // This variable is public
    int defaultVar; // This variable has default access

    public void setvalues(int privateVar, int protectedVar, int publicVar, int defaultVar) {
        this.privateVar = privateVar;
        this.protectedVar = protectedVar;
        this.publicVar = publicVar;
        this.defaultVar = defaultVar;
    }

    public void getvalues() {
        System.out.println("Private Variable: " + privateVar);
        System.out.println("Protected Variable: " + protectedVar);
        System.out.println("Public Variable: " + publicVar);
        System.out.println("Default Variable: " + defaultVar);
    }

    public int[] returnvalues() {
        return new int[]{privateVar, protectedVar, publicVar, defaultVar};
    }

    public void publicMethod() {
        System.out.println("This is a public method.");
    }

    private void privateMethod() {
        System.out.println("This is a private method.");
    }

    protected void protectedMethod() {
        System.out.println("This is a protected method.");
    }

    void defaultMethod() {
        System.out.println("This is a default method.");
    }
}

public class AccessModifiers{
    public static void main(String[] args) {
        AccessModifiersTest obj = new AccessModifiersTest();
        
        // Accessing public method
        obj.publicMethod();
        
        // The following lines would cause compilation errors
        // because privateMethod is private and protectedMethod
        // is protected and not accessible from this context.
        
        //obj.privateMethod(); // Error: privateMethod() has private access in AccessModifiers
        //obj.protectedMethod(); // Error: protectedMethod() has protected access in AccessModifiers
        // obj.defaultMethod(); // Error: defaultMethod() is not public in AccessModifiers; cannot be accessed from outside package

        // Accessing public variable
        obj.publicVar = 10; 
        System.out.println("Public Variable: " + obj.publicVar);

        // The following lines would cause compilation errors
        // because privateVar is private and protectedVar is protected and not accessible from this context.  

        // obj.privateVar = 20; // Error: privateVar has private access in AccessModifiers
        // obj.protectedVar = 30; // Error: protectedVar has protected access in AccessModifiers
        // obj.defaultVar = 40; // Error: defaultVar is not public in AccessModifiers; cannot be accessed from outside package

        obj.setvalues(1, 2, 3, 4); // Setting values using public method to private, protected, default, and public variables
        obj.getvalues(); // Getting values using public method to private, protected, and public variables

        int[] values = obj.returnvalues(); // Getting values using public method to private, protected, and public variables
        System.out.println("Returned Values: Private = " + values[0] + ", Protected = " + values[1] + ", Public = " + values[2] + ", Default = " + values[3] + "]");

    }
}

// public - accessible from anywhere
// private - accessible only within the class cannot be accessed outside the class
// protected - accessible within the package and by subclasses can be accessed outside the package through inheritance only
// default (no modifier) - accessible only within the package cannot be accessed outside the package

// package means the folder where the class is located
