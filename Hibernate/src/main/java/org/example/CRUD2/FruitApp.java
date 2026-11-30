package org.example.CRUD2;

import java.util.Scanner;

public class FruitApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome!!");
        boolean flag = true;
        Bag bag = new Bag();
        while(flag){
            System.out.println("Enter the option: \n 1.insert() \n2.search\n 3.remove\n.4findall\n 5.exit");
            int option = sc.nextInt();
            switch (option){
                case 1:{
                    bag.insert();
                }
                break;
                case 2:{
                    bag.search();
                }
                break;
                case 3:{
                    bag.remove();
                }
                break;
                case 4:{

                }
                break;
                case 5:{
                    flag = false;
                    System.out.println("Thank you!!!");
                }
                break;
            }
        }
    }
}

