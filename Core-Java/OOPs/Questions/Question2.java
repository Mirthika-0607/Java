// Write a Java program to create an abstract class Shape with abstract methods area() and perimeter().
// Then create subclasses Circle and Rectangle that implement these methods.
// In the main method, demonstrate runtime polymorphism by calculating and displaying the area and perimeter of both shapes using a Shape reference.


abstract class Shape{
    abstract void area();
    abstract void perimeter();
}

class Circle extends Shape{
    int r;
    Circle(int r){
        this.r = r;
    }
    @Override
    public void area(){
        System.out.println(3.14*r*r);
    }
    @Override
    public void perimeter(){
        System.out.println(2*3.14*r);
    }
}
class Rectangle extends Shape{
    int l,b;
    Rectangle(int l,int b){
        this.l = l;
        this.b = b;
    }
    @Override
    public void area(){
        System.out.println(l*b);
    }
    @Override
    public void perimeter(){
        System.out.println(2*(l+b));
    }
}
public class Question2{
    public static void main(String argv[]){
        Circle c1 = new Circle(5);
        c1.area();
        c1.perimeter();
        Rectangle r1 = new Rectangle(5,6);
        r1.area();
        r1.perimeter();
    }
}