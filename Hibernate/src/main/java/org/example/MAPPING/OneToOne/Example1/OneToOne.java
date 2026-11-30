package org.example.MAPPING.OneToOne.Example1;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Scanner;

public class OneToOne {
    static EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
    static EntityManager manager = factory.createEntityManager();
    static EntityTransaction transaction = manager.getTransaction();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        while(flag){
            System.out.println("Enter the number:");
            System.out.println("1.Insert() \n 2.Delete() \n 3.Exit");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    transaction.begin();
                    Insert();
                    transaction.commit();
                    manager.clear();
                    break;
                case 2:
                    transaction.begin();
                    delete();
                    transaction.commit();
                    manager.clear();
                    break;
                case 3:
                    flag = false;
                    break;
            }
        }
    }
    public static void Insert(){

        Mobile mobile = new Mobile();
        mobile.setId(101);
        mobile.setBrand("Samsung");

        Battery battery = new Battery();
        battery.setId(101);
        battery.setDuration(1000);
        battery.setMah(1500);

        manager.persist(battery);
        mobile.setBattery(battery);
        manager.persist(mobile);

        System.out.println("Saved");
    }

    public static void delete(){
        Mobile mobile = manager.find(Mobile.class,101);
        if(mobile != null && mobile.getBattery()!=null){
            Battery battery = mobile.getBattery();
            mobile.setBattery(null);
            manager.remove(battery);
        }
    }
}
