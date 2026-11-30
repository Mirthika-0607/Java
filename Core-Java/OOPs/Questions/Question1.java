//Write a Java program to demonstrate method overriding using a base class Animal and a derived class Dog.

class Animal{
    int legs = 4;
    void sleep(){
        System.out.println("ZZZ");
    }
}
class Dogs extends Animal{
    @Override
    void sleep(){
        System.out.println("korrrrr");
        super.sleep();
    }
    void displaylegs(){
        System.out.println(legs);
    }
}


public class Question1{
    public static void main(String argv[]){
        Dogs dog1 = new Dogs();
        dog1.sleep();
        dog1.displaylegs(); 
    }
}
