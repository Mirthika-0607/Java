// final keyword is used to fix the value of a variable, method or class so that it cannot be changed or overridden.
// final variable = a variable that cannot be changed (constant)
// final method = a method that cannot be overridden by subclasses
// final class = a class that cannot be inherited by other classes
class Father{
    final int age = 50; // final variable
    int height;
    final void displayAge(){ // final method
        System.out.println("Father's age is: " + age);
    }
}

final class Daughter extends Father{

    public Daughter() {
    }
    // int age; //error: cannot override the final variable age
    // void displayAge(){
    //     System.out.println("Daughter's age is: " + age);
    // }
    //  the method displayAge() in Daughter cannot override the final method in Father
    
}

// class Granddaughter extends Daughter{}
// cannot be extended or inherited because Daughter is a final class

public class FinalKeyword{
    public static void main(String argv[]){
        Father father = new Father();
        // father.age = 60; // error: cannot assign a value to final variable age
        father.displayAge(); // output: 50
        father.height = 180; // Accessing instance variable through an instance
        System.out.println("Father's height is: " + father.height);
        Daughter daughter = new Daughter();
        daughter.displayAge(); // output: 50
    }
}