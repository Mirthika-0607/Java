// polymorphism = poly (many) + morphism (forms)
// polymorphism = ability of an object to take on many forms
// 1. Compile time polymorphism = method overloading (static binding)
// 2. Runtime polymorphism = method overriding (dynamic binding)
// method overloading = multiple methods with the same name but different parameters (different type or number of parameters)
// method overriding = a subclass (child class) has a method with the same name and parameters as a method in its superclass (parent class)
// In Java, polymorphism is mainly achieved through method overloading and method overriding.

class MathUtils {
    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to add three integers
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method to add two double values
    public double add(double a, double b) {
        return a + b;
    }
}

public class Overloading {
    public static void main(String[] args) {
        MathUtils math = new MathUtils();
        System.out.println("Sum of 2 and 3: " + math.add(2, 3)); // Calls add(int, int)
        System.out.println("Sum of 2, 3 and 4: " + math.add(2, 3, 4)); // Calls add(int, int, int)
        System.out.println("Sum of 2.5 and 3.5: " + math.add(2.5, 3.5)); // Calls add(double, double)
    }
}
