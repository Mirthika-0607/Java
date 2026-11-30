package org.example.Basic2;


import java.util.Scanner;

public class Test {
    public static void main(String[] argv){
        boolean flag = true;
        Scanner sc = new Scanner(System.in);
        while(flag) {
            System.out.println("Enter your choice: ");
            System.out.println("1.Insert\n2.Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    Operations.insert();
                    break;
                case 2:
                    flag = false;
                    break;
            }
        }
    }
}
