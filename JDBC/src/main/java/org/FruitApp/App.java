package org.FruitApp;

import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        Bag bag = new Bag();
        while (flag){
            System.out.println("1.Insert\n2.Search\n3.Remove\n4.List Fruits\n5.Exit");
            int opt = sc.nextInt();
            switch (opt){
                case 1:
                {
                    bag.addFruit();
                }
                break;
                case 2:
                {
                    bag.search();
                }
                break;
                case 3:
                {
                    bag.remove();
                }break;
                case 4:
                {
                    bag.display();
                }break;
                case 5:
                {

                }break;
                default:
                    System.out.println("Wrong input");
                    break;
            }

            }
        }
    }
