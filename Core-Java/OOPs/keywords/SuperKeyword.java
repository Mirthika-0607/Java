// super keyword is used to access the methods and constructors of the parent class (superclass) from the child class (subclass).
// super can be used to refer to the immediate parent class object.
class Animal { // Parent class (superclass)
    String animal = "Animal";
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal { // Child class (subclass)
    String animal = "Dog";
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
    void parentSound() {
        super.sound(); // Call the method from the parent class (Animal)
    }
    void printAnimal() {
        System.out.println(animal); // prints the animal variable from Dog class
        System.out.println(super.animal); // prints the animal variable from Animal class
    }
}
public class SuperKeyword {
    public static void main(String[] args) {
        Dog myDog = new Dog(); // Create a Dog object
        myDog.sound(); // Call the overridden method from Dog class (outputs "Dog barks")
        myDog.parentSound(); // Call the method from the parent class (Animal) using super (outputs "Animal makes a sound")
        myDog.printAnimal(); // prints the animal variable from Dog class and Animal class
    }
}
