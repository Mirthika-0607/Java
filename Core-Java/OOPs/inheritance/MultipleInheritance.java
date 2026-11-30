// in Java, multiple inheritance is not supported directly to avoid complexity and ambiguity.
// However, it can be achieved using interfaces.
// An interface is a reference type in Java, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types.
// Interfaces cannot contain instance fields or constructors. 
interface A {
    void methodA(); // Abstract method (no body)
}
interface B {
    void methodB(); // Abstract method (no body)
}
class C implements A, B { // Class C implements both interfaces A and B
    @Override
    public void methodA() { // Provide implementation for methodA
        System.out.println("Method A from interface A");
    }
    @Override
    public void methodB() { // Provide implementation for methodB
        System.out.println("Method B from interface B");
    }
}
public class MultipleInheritance {
    public static void main(String[] args) {
        C obj = new C(); // Create an object of class C
        obj.methodA(); // Call methodA (outputs "Method A from interface A")
        obj.methodB(); // Call methodB (outputs "Method B from interface B")
    }
}