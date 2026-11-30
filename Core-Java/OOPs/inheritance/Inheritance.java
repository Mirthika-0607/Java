// Inheritance - The mechanism in OOP that allows one class to inherit the properties and methods of another class.
// It promotes code reusability and establishes a hierarchical relationship between classes.
// In Java, inheritance is implemented using the "extends" keyword.


class Animal { // Parent class (superclass)
// parent class cannot access child class methods and variables
    void eat() {
        System.out.println("This animal eats food.");
    }
}
class Dog extends Animal { // Child class (subclass) that inherits from Animal
// child can access the parent class methods and variables
    void bark() {
        System.out.println("The dog barks.");
    }
}
class Cat extends Animal { // Child class (subclass) that inherits from Animal
    void meow() {
        System.out.println("The cat meows.");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Dog myDog = new Dog(); // Create a Dog object
        myDog.eat(); // Call the inherited method from Animal class
        myDog.bark(); // Call the method from Dog class

        Cat myCat = new Cat(); // Create a Cat object
        myCat.eat(); // Call the inherited method from Animal class
        myCat.meow(); // Call the method from Cat class
    }
}