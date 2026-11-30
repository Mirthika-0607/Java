// hierarchical inheritance = multiple subclasses (child classes) inherit the properties and behaviors (methods) of a single superclass (parent class)
class Animal { // Parent class (superclass)
    void sleep() {
        System.out.println("Zzz");
    }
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

class Cat extends Animal { // Child class (subclass)
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Hierarchical {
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