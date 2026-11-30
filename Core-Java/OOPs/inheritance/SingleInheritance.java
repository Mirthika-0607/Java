// single inheritance = a subclass (child class) inherits the properties and behaviors (methods) of a single superclass (parent class)
class Animal { // Parent class (superclass)
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal { // Child class (subclass)
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Animal myAnimal = new Animal(); // Create an Animal object
        Animal myDog = new Dog(); // Create a Dog object

        myAnimal.sound(); // Call the method from Animal class (outputs "Animal makes a sound")
        myDog.sound(); // Call the overridden method from Dog class (outputs "Dog barks")
    }
}