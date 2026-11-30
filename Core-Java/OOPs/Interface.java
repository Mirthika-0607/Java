// interface is not a class, it is a reference type in Java, similar to a class, that can contain only constants, method signatures, default methods, static methods, and nested types.
// Interfaces cannot contain instance fields or constructors.
// An interface is a contract that a class can implement. When a class implements an interface using implement keyword, it agrees to provide implementations for all the methods declared in the interface.
// A class can implement multiple interfaces, which allows for a form of multiple inheritance in Java.
interface Animal { // Interface
    void eat(); // Abstract method (no body)
    void sleep(); // Abstract method (no body)
}
class Dog implements Animal { // Class that implements the Animal interface
    @Override
    public void eat() { // Provide implementation for eat method
        System.out.println("The dog eats.");
    }
    @Override
    public void sleep() { // Provide implementation for sleep method
        System.out.println("The dog sleeps.");
    }
    // public void eat()=> public keyword is mandatory while implementing the interface methods because the methods in the interface are implicitly public.
}
class Cat implements Animal { // Class that implements the Animal interface
    @Override
    public void eat() { // Provide implementation for eat method
        System.out.println("The cat eats.");
    }
    @Override
    public void sleep() { // Provide implementation for sleep method
        System.out.println("The cat sleeps.");
    }
}
class Interface {
    public static void main(String[] args) {
        Dog myDog = new Dog(); // Create a Dog object
        myDog.eat(); // Call the eat method
        myDog.sleep(); // Call the sleep method

        Cat myCat = new Cat(); // Create a Cat object
        myCat.eat(); // Call the eat method
        myCat.sleep(); // Call the sleep method
    }
}