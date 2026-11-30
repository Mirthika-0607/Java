// Encapsulation - The bundling of data (attributes) and methods (functions) that operate on the data into a single unit or class
// and restricting direct access to some of the object's components. This is a fundamental concept in OOP that helps in protecting the internal state of an object and only exposing a controlled interface to the outside world.
// In Java, encapsulation is achieved using access modifiers (private, protected, public, and default) to restrict access to the class's fields and methods.
// Example: in real life, a class can be thought of as a capsule that contains data and methods to manipulate that data, while restricting direct access to the internal workings of the capsule.
class Encapsulation {
    private String name; // private variable, cannot be accessed directly outside this class
    private int age; // private variable, cannot be accessed directly outside this class

    // Public getter method for name
    public String getName() {
        return name;
    }

    // Public setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Public getter method for age
    public int getAge() {
        return age;
    }

    // Public setter method for age
    public void setAge(int age) {
        if (age > 0) { // Simple validation to ensure age is positive
            this.age = age;
        } else {
            System.out.println("Please enter a valid age.");
        }
    }
}

public class Encapsulations {
    public static void main(String[] args) {
        Encapsulation person = new Encapsulation();
        
        // Setting values using setter methods
        person.setName("John");
        person.setAge(25);
        
        // Getting values using getter methods
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());
        
        // Trying to set an invalid age
        person.setAge(-5); // This will trigger the validation message
    }
}

// encasulation vs abstraction
// Encapsulation is about bundling the data (attributes) and methods (functions) that operate on the data into a single unit or class, and restricting direct access to some of the object's components using access modifiers (private, protected, public, default).
// Abstraction is about hiding the complex implementation details and showing only the essential features of the object, often achieved using abstract classes and interfaces.
// Example of abstraction is when you drive a car, you don't need to know how the engine works, you just need to know how to operate the car (steering, brakes, etc.)
// Encapsulation is about data protection and bundling, while abstraction is about simplifying  complexity by hiding unnecessary details.