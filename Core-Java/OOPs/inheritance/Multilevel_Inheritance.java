// multilevel inheritance = a subclass (child class) inherits the properties and behaviors (methods) of a superclass (parent class), and can also have its own subclass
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

class Puppy extends Dog { // Child class (subclass)
    @Override
    void sound() {
        System.out.println("Puppy whines");
    }
}

public class Multilevel_Inheritance {
    public static void main(String[] args) {
        Animal myAnimal = new Animal(); // Create an Animal object
        Animal myDog = new Dog(); // Create a Dog object
        Animal myPuppy = new Puppy(); // Create a Puppy object

        myAnimal.sound(); // Call the method from Animal class (outputs "Animal makes a sound")
        myDog.sound(); // Call the overridden method from Dog class (outputs "Dog barks")
        myPuppy.sound(); // Call the overridden method from Puppy class (outputs "Puppy whines")
    }
}