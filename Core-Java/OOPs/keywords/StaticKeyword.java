// static keyword is used to create variables and methods that belong to the class rather than to any specific instance of the class.
// This means that static members can be accessed without creating an instance of the class.
// Static members are shared among all instances of the class, meaning that there is only one copy
// the public static void main(String[] args) {} in this static method is used to access the main method without creating an instance of the class.
class Father{
    static int age; // static variable
    int height; // instance variable
    static void displayAge(){ // static method
        System.out.println("Father's age is: " + age);
    }
}
class Daughter{
    static int age;
    int height;
    static void displayAge(){
        System.out.println("Daughter's age is: " + age);
    }
}
public class StaticKeyword {
    public static void main(String[] args) {

        // static variable
        Father.age = 50; // Accessing static variable without creating an instance
        Father.displayAge(); // Accessing static method without creating an instance

        Daughter.age = 20; // Accessing static variable without creating an instance
        Daughter.displayAge(); // Accessing static method without creating an instance

        Father.displayAge(); // output: 20


        // instance variable
        Father father1 = new Father();
        father1.height = 180; // Accessing instance variable through an instance
        System.out.println("Father's height is: " + father1.height);
        Daughter daughter1 = new Daughter();
        daughter1.height = 160; // Accessing instance variable through an instance
        System.out.println("Daughter's height is: " + daughter1.height);
    }
}

// static variable
//  Father.age = 50; 
//  Daughter.age = 20;
// the age is same for all the instance this fater and daughter class because of static keyword
// if i change the age for father it will also affect the daughters age 

// non static variable or instance variable
// if i change the height for father it will not affect the daughters height because height is instance variable



