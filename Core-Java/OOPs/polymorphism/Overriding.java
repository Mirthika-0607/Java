// overriding = child class (subclass) provides a specific implementation of a method that is already defined in its parent class (superclass)
// used to achieve runtime polymorphism
class Animal { // Parent class (superclass)
    public void sleep() {
        System.out.println("Zzz");
    }

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal { // Child class (subclass)
    @Override
    void sound() { // Overriding the sound method
        System.out.println("Dog barks");
    }
}

class Cat extends Animal { // Child class (subclass)
    @Override
    void sound() { // Overriding the sound method
        System.out.println("Cat meows");
    }
}
public class Overriding {
    public static void main(String[] args) {
        Animal myAnimal = new Animal(); // Create an Animal object
        Animal myDog = new Dog(); // Create a Dog object
        Animal myCat = new Cat(); // Create a Cat object

        myAnimal.sound(); // Call the method from Animal class (outputs "Animal makes a sound")
        myDog.sound(); // Call the overridden method from Dog class (outputs "Dog barks")
        myCat.sound(); // Call the overridden method from Cat class (outputs "Cat meows")

        myAnimal.sleep(); // Call the inherited method from Animal class (outputs "Zzz")
        myDog.sleep(); // Call the inherited method from Animal class (outputs "Zzz")
        myCat.sleep(); // Call the inherited method from Animal class (outputs "Zzz")
    }
}