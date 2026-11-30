// Abstraction - The concept of hiding the complex implementation details and showing only the essential features of the object.
//example: when you drive a car, you don't need to know how the engine works, you just need to know how to operate the car (steering, brakes, etc.)
// In Java, abstraction is achieved using abstract classes and interfaces.
// for abstract class the object cannot be created ,the object will be created by the subclass that inherits the abstract class and provides implementation for the abstract methods.
// An abstract class can have both abstract methods (without a body) and regular methods (with a body).
// An abstract method is a method that is declared without an implementation (without a body).


abstract class Animal { // Abstract class
    // Abstract method (does not have a body)
    public abstract void sound();
    // Regular method
    public void sleep() {
        System.out.println("Zzz");
    }
}
class Dog extends Animal { // Subclass (inherit from Animal)
    @Override
    public void sound() { // Provide implementation for abstract method
        System.out.println("Woof");
    }
}
class Cat extends Animal { // Subclass (inherit from Animal)
    @Override
    public void sound() { // Provide implementation for abstract method
        System.out.println("Meow");
    }
}
public class Abstraction {
    public static void main(String[] args) {
        Animal myDog = new Dog(); // Create a Dog object
        Animal myCat = new Cat(); // Create a Cat object
        myDog.sound(); // Call the sound method (outputs "Woof")
        myDog.sleep(); // Call the sleep method (outputs "Zzz")
        myCat.sound(); // Call the sound method (outputs "Meow")
        myCat.sleep(); // Call the sleep method (outputs "Zzz")
    }
}