// this keyword = refers to the current object in a method or constructor
// this can be used to refer to any member of the current object (variables, methods, constructors)
class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name; // this.name refers to the instance variable, name refers to the parameter
        this.age = age; // this.age refers to the instance variable, age refers to the parameter
    }
    void display() {
        System.out.println("Name: " + this.name); // this.name refers to the instance variable
        System.out.println("Age: " + this.age); // this.age refers to the instance variable
    }
}


public class ThisKeyword {
    public static void main(String[] args) {
        Person person = new Person("Alice", 30); // Create a Person object
        person.display(); // Call the display method
    }
}