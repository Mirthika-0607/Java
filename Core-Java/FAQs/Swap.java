public class Swap{
    public static void main(String[] argv){
        int a = 30;
        int b = 40;
        // logic 1
        System.out.println("Before swap: a=" + a + ", b=" + b);
        int t = a;
        a = b;
        b = t;
        System.out.println("After swap: a=" + a + ", b=" + b);
        // logic 2
        System.out.println("Before swap: a=" + a + ", b=" + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After swap: a=" + a + ", b=" + b);
        // logic 3
        System.out.println("Before swap: a=" + a + ", b=" + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swap: a=" + a + ", b=" + b);
        // logic 4
        System.out.println("Before swap: a=" + a + ", b=" + b);
        a = (a * b) / (b = a);
        System.out.println("After swap: a=" + a + ", b=" + b);
        // logic 5
        System.out.println("Before swap: a=" + a + ", b=" + b);
        a = a - b + (b = a);
        System.out.println("After swap: a=" + a + ", b=" + b);
    }
}